# Système de Gestion d'Accès (SGA) — ISGE-BF 2025-2026
## Sujet 1 : Gestion des Accès

---

## Structure du projet

```
sga/
├── sql/
│   ├── 01_creation_tables.sql     ← Schéma Oracle (tables, séquences, triggers, index)
│   ├── 02_donnees_test.sql        ← Jeu de données (15 personnes, 8 lieux, 12 accès…)
│   └── 03_requetes_utiles.sql     ← Requêtes de démo pour le jury
│
└── src/
    ├── model/
    │   ├── Personne.java          ← Entité Personne (partie commune)
    │   ├── Badge.java             ← Entité Badge / carte Léo (partie commune)
    │   ├── Lieu.java              ← Entité Lieu (partie commune)
    │   ├── TypeAcces.java         ← Entité Type d'accès (Sujet 1)
    │   └── Acces.java             ← Entité Accès physique (Sujet 1)
    │
    ├── dao/
    │   ├── ConnexionDB.java       ← Singleton JDBC Oracle
    │   ├── PersonneDAO.java       ← CRUD T_PERSONNE
    │   ├── BadgeDAO.java          ← CRUD T_BADGE
    │   ├── LieuDAO.java           ← CRUD T_LIEU
    │   ├── TypeAccesDAO.java      ← CRUD T_TYPE_ACCES
    │   └── AccesDAO.java          ← CRUD T_ACCES + jointures
    │
    ├── service/
    │   ├── PersonneService.java   ← Logique métier Personnes
    │   └── AccesService.java      ← Logique métier Accès + Types + Lieux
    │
    └── vue/
        ├── LoginFrame.java        ← Fenêtre de connexion
        ├── MainFrame.java         ← Fenêtre principale (onglets)
        ├── PersonnePanel.java     ← IHM gestion Personnes
        ├── BadgePanel.java        ← IHM gestion Badges
        ├── LieuPanel.java         ← IHM gestion Lieux
        ├── TypeAccesPanel.java    ← IHM gestion Types d'accès
        └── AccesPanel.java        ← IHM gestion Accès (module principal)
```

---

## Prérequis et installation

### 1. Base de données Oracle Express

```sql
-- Créer l'utilisateur SGA dans SQL Developer
CREATE USER sga_user IDENTIFIED BY sga_pass;
GRANT CONNECT, RESOURCE TO sga_user;
GRANT CREATE SESSION TO sga_user;
ALTER USER sga_user QUOTA UNLIMITED ON USERS;

-- Puis exécuter dans l'ordre :
-- 1. sql/01_creation_tables.sql
-- 2. sql/02_donnees_test.sql
```

### 2. Eclipse + Java 8

- Importer le projet comme **Java Project** dans Eclipse
- Ajouter le driver JDBC Oracle dans le Build Path :
  `ojdbc8.jar` (disponible sur le site Oracle ou dans `$ORACLE_HOME/jdbc/lib/`)
- Point d'entrée : `vue.LoginFrame` → **Run As > Java Application**

### 3. Identifiants de démonstration

| Champ | Valeur |
|-------|--------|
| Identifiant | `admin` |
| Mot de passe | `sga2026` |

---

## Architecture — Modèle en couches (MVC)

```
┌─────────────────────────────────────┐
│           VUE (Swing)               │  ← PersonnePanel, AccesPanel…
│  LoginFrame / MainFrame / *Panel    │
└──────────────┬──────────────────────┘
               │ appels service
┌──────────────▼──────────────────────┐
│         SERVICE (métier)            │  ← validation, règles métier
│  PersonneService / AccesService     │
└──────────────┬──────────────────────┘
               │ appels DAO
┌──────────────▼──────────────────────┐
│           DAO (JDBC)                │  ← requêtes SQL Oracle
│  PersonneDAO / AccesDAO / …         │
└──────────────┬──────────────────────┘
               │ connexion JDBC
┌──────────────▼──────────────────────┐
│        Oracle Express (XE)          │
│  T_PERSONNE / T_BADGE / T_LIEU      │
│  T_TYPE_ACCES / T_ACCES             │
└─────────────────────────────────────┘
```

---

## Règles métier implémentées

| # | Règle | Implémentation |
|---|-------|----------------|
| 1 | Un accès n'appartient qu'à **un seul lieu** | FK `T_ACCES.ID_LIEU → T_LIEU` + message IHM |
| 2 | Une personne ne peut avoir qu'**un seul badge ACTIF** | Trigger `TRG_BADGE_UNICITE_ACTIF` |
| 3 | **Pas de suppression physique** des personnes | `desactiver()` → `STATUT = 0` |
| 4 | Un type d'accès lié à des accès **ne peut être supprimé** | Vérification dans `TypeAccesDAO.supprimer()` |
| 5 | Toutes les saisies sont **validées côté application** | Classes `*Service` |

---

## Modèle de données

```
T_PERSONNE          T_BADGE              T_LIEU
──────────          ───────              ──────
ID_PERSONNE ◄──┐    NUM_BADGE (PK)       ID_LIEU (PK) ◄──┐
NOM            │    DATE_EMISSION        LIBELLE          │
PRENOM         └──  ID_PERSONNE (FK)     EMPLACEMENT      │
DATE_NAISSANCE      DATE_EXPIRATION      HORAIRE_OUV      │
FONCTION            STATUT               MAX_SIMULTANE    │
STATUT              DATE_SUPPRESSION     STATUT           │
                    MOTIF_SUPPRESSION                     │
                                                          │
T_TYPE_ACCES        T_ACCES                              │
────────────        ───────                              │
ID_TYPE (PK) ◄───   ID_ACCES (PK)                        │
LIBELLE             LIBELLE                              │
DESCRIPTION         DESCRIPTION                          │
                    ID_TYPE (FK) ─────────────►          │
                    ID_LIEU (FK) ────────────────────────┘
```

---

## Scénarios de test (PVL)

### Scénario 1 — Créer un accès nominal
**Entrée :** Libellé="Porte Labo B", Type="Porte", Lieu="Laboratoire Electronique"  
**Sortie attendue :** Accès créé, visible dans le tableau, associé à 1 seul lieu  
**Résultat BD :** `SELECT * FROM T_ACCES WHERE LIBELLE='Porte Labo B'` → 1 ligne

### Scénario 2 — Filtrer par lieu
**Entrée :** Sélectionner "Parking enseignants" dans le filtre Lieu  
**Sortie attendue :** Affichage des 2 barrières (entrée + sortie) uniquement

### Scénario 3 — Contrainte badge unique
**Entrée :** Créer un 2e badge ACTIF pour une personne ayant déjà un badge ACTIF  
**Sortie attendue :** Erreur `ORA-20001` levée par le trigger, message affiché dans l'IHM

### Scénario 4 — Désactivation personne
**Entrée :** Désactiver la personne YAMEOGO Estelle (ID=15)  
**Sortie attendue :** `STATUT=0`, personne invisible dans la liste active, badge non supprimé physiquement

### Scénario 5 — Suppression type utilisé
**Entrée :** Tenter de supprimer le type "Porte" (utilisé par plusieurs accès)  
**Sortie attendue :** Message "Impossible de supprimer : des accès utilisent ce type."
