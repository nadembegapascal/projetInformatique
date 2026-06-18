-- ============================================================
-- SYSTÈME DE GESTION D'ACCÈS (SGA) — ISGE-BF 2025-2026
-- Script 02 : Alimentation des données de test
-- ============================================================

-- ============================================================
-- 1. PERSONNES (15 entrées)
-- ============================================================
INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'KABORE',   'Adama',    TO_DATE('1998-03-14','YYYY-MM-DD'), 'ETUDIANT',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'TRAORE',   'Fatima',   TO_DATE('1999-07-22','YYYY-MM-DD'), 'ETUDIANT',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'OUEDRAOGO','Inoussa',  TO_DATE('2000-01-05','YYYY-MM-DD'), 'ETUDIANT',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'SAWADOGO', 'Mariam',   TO_DATE('1999-11-30','YYYY-MM-DD'), 'ETUDIANT',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'ZONGO',    'Boureima', TO_DATE('1997-05-18','YYYY-MM-DD'), 'ETUDIANT',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'NAGALO',   'Alexis',   TO_DATE('1985-09-12','YYYY-MM-DD'), 'ENSEIGNANT',  1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'CONGO',    'Solange',  TO_DATE('1980-04-25','YYYY-MM-DD'), 'ENSEIGNANT',  1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'DIALLO',   'Moussa',   TO_DATE('1983-08-10','YYYY-MM-DD'), 'ENSEIGNANT',  1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'SOME',     'Clarisse', TO_DATE('1990-02-28','YYYY-MM-DD'), 'PERSONNEL',   1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'ILBOUDO',  'Pascal',   TO_DATE('1988-06-15','YYYY-MM-DD'), 'PERSONNEL',   1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'PARE',     'Jean',     TO_DATE('1992-12-03','YYYY-MM-DD'), 'SECURITE',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'SANKARA',  'Ali',      TO_DATE('1995-07-07','YYYY-MM-DD'), 'SECURITE',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'BARRY',    'Roukiatou', TO_DATE('2001-03-19','YYYY-MM-DD'), 'VISITEUR',   1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'COMPAORE', 'David',    TO_DATE('2000-10-08','YYYY-MM-DD'), 'ETUDIANT',    1);

INSERT INTO T_PERSONNE (ID_PERSONNE, NOM, PRENOM, DATE_NAISSANCE, FONCTION, STATUT)
VALUES (SEQ_PERSONNE.NEXTVAL, 'YAMEOGO', 'Estelle',  TO_DATE('1998-08-21','YYYY-MM-DD'), 'ETUDIANT',    0); -- inactif

-- ============================================================
-- 2. LIEUX (8 lieux du campus ISGE-BF)
-- ============================================================
INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Entrée principale',
        'Rez-de-chaussée, façade nord',
        'Lun-Sam 06h30-22h00',
        0, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Amphithéâtre A',
        'Bâtiment principal, RDC',
        'Lun-Ven 07h00-20h00',
        300, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Salle informatique 12',
        'Bâtiment A, 1er étage',
        'Lun-Sam 07h00-18h00',
        30, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Laboratoire Electronique',
        'Bâtiment B, RDC',
        'Lun-Ven 08h00-17h00',
        25, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Administration',
        'Bâtiment principal, 1er étage',
        'Lun-Ven 08h00-16h30',
        10, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Parking enseignants',
        'Côté ouest du campus',
        'Lun-Sam 06h00-22h00',
        20, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Salle serveurs DSI',
        'Sous-sol bâtiment A',
        'Accès restreint 24h/24',
        5, 'OUVERT');

INSERT INTO T_LIEU (ID_LIEU, LIBELLE, EMPLACEMENT, HORAIRE_OUV, MAX_SIMULTANE, STATUT)
VALUES (SEQ_LIEU.NEXTVAL, 'Bibliothèque',
        'Bâtiment C, RDC et 1er',
        'Lun-Sam 08h00-20h00',
        60, 'FERME'); -- fermée pour travaux

-- ============================================================
-- 3. BADGES (1 badge actif par personne active)
-- ============================================================
INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-2025-001', TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2026-08-31','YYYY-MM-DD'), 'ACTIF', 1);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-2025-002', TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2026-08-31','YYYY-MM-DD'), 'ACTIF', 2);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-2025-003', TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2026-08-31','YYYY-MM-DD'), 'ACTIF', 3);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-2025-004', TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2026-08-31','YYYY-MM-DD'), 'ACTIF', 4);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-2025-005', TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2026-08-31','YYYY-MM-DD'), 'ACTIF', 5);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-ENS-001',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2027-08-31','YYYY-MM-DD'), 'ACTIF', 6);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-ENS-002',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2027-08-31','YYYY-MM-DD'), 'ACTIF', 7);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-ENS-003',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2027-08-31','YYYY-MM-DD'), 'SUSPENDU', 8);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-ADM-001',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2028-08-31','YYYY-MM-DD'), 'ACTIF', 9);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-ADM-002',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2028-08-31','YYYY-MM-DD'), 'ACTIF', 10);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-SEC-001',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2028-08-31','YYYY-MM-DD'), 'ACTIF', 11);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-SEC-002',  TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2028-08-31','YYYY-MM-DD'), 'ACTIF', 12);

INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-2025-014', TO_DATE('2025-09-01','YYYY-MM-DD'), TO_DATE('2026-08-31','YYYY-MM-DD'), 'ACTIF', 14);

-- Badge expiré (exemple)
INSERT INTO T_BADGE (NUM_BADGE, DATE_EMISSION, DATE_EXPIRATION, STATUT, ID_PERSONNE)
VALUES ('LEO-OLD-001', TO_DATE('2024-09-01','YYYY-MM-DD'), TO_DATE('2025-08-31','YYYY-MM-DD'), 'EXPIRE', 3);

-- ============================================================
-- 4. TYPES D'ACCÈS (Sujet 1)
-- ============================================================
INSERT INTO T_TYPE_ACCES (ID_TYPE, LIBELLE, DESCRIPTION)
VALUES (SEQ_TYPE_ACCES.NEXTVAL, 'Porte',
        'Porte physique standard à contrôle électronique par badge');

INSERT INTO T_TYPE_ACCES (ID_TYPE, LIBELLE, DESCRIPTION)
VALUES (SEQ_TYPE_ACCES.NEXTVAL, 'Portillon',
        'Portillon tournant ou à poussée, pour les couloirs et zones de flux modéré');

INSERT INTO T_TYPE_ACCES (ID_TYPE, LIBELLE, DESCRIPTION)
VALUES (SEQ_TYPE_ACCES.NEXTVAL, 'Barrière',
        'Barrière motorisée pour zones à accès restreint ou espaces extérieurs');

INSERT INTO T_TYPE_ACCES (ID_TYPE, LIBELLE, DESCRIPTION)
VALUES (SEQ_TYPE_ACCES.NEXTVAL, 'Parking',
        'Borne ou barrière de contrôle d accès au parking');

INSERT INTO T_TYPE_ACCES (ID_TYPE, LIBELLE, DESCRIPTION)
VALUES (SEQ_TYPE_ACCES.NEXTVAL, 'Ascenseur',
        'Commande d ascenseur restreinte par badge (accès aux étages sécurisés)');

-- ============================================================
-- 5. ACCÈS (Sujet 1 — points physiques associés aux lieux)
-- Contrainte : 1 accès → 1 seul lieu
-- ============================================================

-- Accès de l'Entrée principale (ID_LIEU = 1)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Portail principal nord',
        'Portail d entrée principale côté rue, accès tous badges actifs', 3, 1);

INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Portillon piéton nord',
        'Portillon latéral pour les piétons, côté gardiennage', 2, 1);

-- Accès de l'Amphithéâtre A (ID_LIEU = 2)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Porte amphi A — entrée principale',
        'Porte principale de l amphithéâtre A, accès étudiants et enseignants', 1, 2);

INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Porte amphi A — sortie de secours',
        'Sortie de secours amphi A, déverrouillage automatique en cas d alarme', 1, 2);

-- Accès Salle informatique 12 (ID_LIEU = 3)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Porte salle info 12',
        'Accès unique à la salle informatique 12, badge enseignants et étudiants inscrits', 1, 3);

-- Accès Laboratoire Electronique (ID_LIEU = 4)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Porte labo électronique',
        'Accès restreint, enseignants et étudiants autorisés uniquement', 1, 4);

INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Portillon labo — zone de stockage',
        'Zone de stockage matériel, accès responsable labo uniquement', 2, 4);

-- Accès Administration (ID_LIEU = 5)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Porte administration',
        'Accès personnel administratif, sur rendez-vous pour visiteurs', 1, 5);

-- Accès Parking enseignants (ID_LIEU = 6)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Barrière parking enseignants — entrée',
        'Entrée parking réservé enseignants et personnel', 4, 6);

INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Barrière parking enseignants — sortie',
        'Sortie parking, levée automatique à la détection du véhicule', 4, 6);

-- Accès Salle serveurs DSI (ID_LIEU = 7)
INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Porte sécurisée salle serveurs',
        'Accès ultra-restreint DSI, badge personnel DSI uniquement + code PIN', 1, 7);

INSERT INTO T_ACCES (ID_ACCES, LIBELLE, DESCRIPTION, ID_TYPE, ID_LIEU)
VALUES (SEQ_ACCES.NEXTVAL, 'Ascenseur DSI',
        'Ascenseur privé accès sous-sol salle serveurs, badge DSI obligatoire', 5, 7);

COMMIT;

-- ============================================================
-- VÉRIFICATION DES DONNÉES INSÉRÉES
-- ============================================================
PROMPT '=== Vérification des données ===';

SELECT 'PERSONNES'  AS ENTITE, COUNT(*) AS NB FROM T_PERSONNE  UNION ALL
SELECT 'BADGES',               COUNT(*)        FROM T_BADGE     UNION ALL
SELECT 'LIEUX',                COUNT(*)        FROM T_LIEU      UNION ALL
SELECT 'TYPES_ACCES',          COUNT(*)        FROM T_TYPE_ACCES UNION ALL
SELECT 'ACCES',                COUNT(*)        FROM T_ACCES;

PROMPT '==> Données de test insérées avec succès.';
