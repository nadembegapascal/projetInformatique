-- ============================================================
-- SYSTÈME DE GESTION D'ACCÈS (SGA) — ISGE-BF 2025-2026
-- Script 03 : Requêtes utiles (démonstration jury / PVL)
-- ============================================================

-- ============================================================
-- 1. VUE COMPLÈTE DES ACCÈS avec type et lieu
--    Démontre la jointure des 3 tables Sujet 1
-- ============================================================
SELECT
    a.ID_ACCES,
    a.LIBELLE                   AS "Point d accès",
    t.LIBELLE                   AS "Type",
    l.LIBELLE                   AS "Lieu",
    l.EMPLACEMENT               AS "Emplacement",
    l.STATUT                    AS "Statut lieu",
    a.DESCRIPTION
FROM T_ACCES a
JOIN T_TYPE_ACCES t ON a.ID_TYPE = t.ID_TYPE
JOIN T_LIEU       l ON a.ID_LIEU = l.ID_LIEU
ORDER BY l.LIBELLE, t.LIBELLE, a.LIBELLE;

-- ============================================================
-- 2. FILTRE : tous les accès d'un lieu donné
--    Scénario PVL : filtrer par lieu "Parking enseignants"
-- ============================================================
SELECT
    a.LIBELLE       AS "Point d accès",
    t.LIBELLE       AS "Type",
    a.DESCRIPTION
FROM T_ACCES a
JOIN T_TYPE_ACCES t ON a.ID_TYPE = t.ID_TYPE
JOIN T_LIEU       l ON a.ID_LIEU = l.ID_LIEU
WHERE l.LIBELLE = 'Parking enseignants'
ORDER BY a.LIBELLE;

-- ============================================================
-- 3. FILTRE : tous les accès d'un type donné
--    Scénario PVL : lister toutes les "Porte"
-- ============================================================
SELECT
    a.LIBELLE       AS "Point d accès",
    l.LIBELLE       AS "Lieu associé",
    a.DESCRIPTION
FROM T_ACCES a
JOIN T_TYPE_ACCES t ON a.ID_TYPE = t.ID_TYPE
JOIN T_LIEU       l ON a.ID_LIEU = l.ID_LIEU
WHERE t.LIBELLE = 'Porte'
ORDER BY l.LIBELLE;

-- ============================================================
-- 4. COMPTAGE : nombre d'accès par lieu
--    Démontre la règle "1 lieu → N accès"
-- ============================================================
SELECT
    l.LIBELLE           AS "Lieu",
    COUNT(a.ID_ACCES)   AS "Nombre d accès"
FROM T_LIEU l
LEFT JOIN T_ACCES a ON l.ID_LIEU = a.ID_LIEU
GROUP BY l.LIBELLE
ORDER BY COUNT(a.ID_ACCES) DESC;

-- ============================================================
-- 5. COMPTAGE : nombre d'accès par type
-- ============================================================
SELECT
    t.LIBELLE           AS "Type",
    COUNT(a.ID_ACCES)   AS "Nombre d accès"
FROM T_TYPE_ACCES t
LEFT JOIN T_ACCES a ON t.ID_TYPE = a.ID_TYPE
GROUP BY t.LIBELLE
ORDER BY COUNT(a.ID_ACCES) DESC;

-- ============================================================
-- 6. BADGES : synthèse par statut
-- ============================================================
SELECT
    b.STATUT,
    COUNT(*) AS "Nombre de badges"
FROM T_BADGE b
GROUP BY b.STATUT
ORDER BY b.STATUT;

-- ============================================================
-- 7. BADGES ACTIFS avec informations personne
-- ============================================================
SELECT
    b.NUM_BADGE,
    p.NOM || ' ' || p.PRENOM   AS "Titulaire",
    p.FONCTION,
    b.DATE_EMISSION,
    b.DATE_EXPIRATION,
    CASE
        WHEN b.DATE_EXPIRATION < SYSDATE THEN 'EXPIRÉ'
        WHEN b.DATE_EXPIRATION < SYSDATE + 30 THEN 'EXPIRE BIENTÔT'
        ELSE 'VALIDE'
    END AS "Validité"
FROM T_BADGE b
JOIN T_PERSONNE p ON b.ID_PERSONNE = p.ID_PERSONNE
WHERE b.STATUT = 'ACTIF'
ORDER BY b.DATE_EXPIRATION;

-- ============================================================
-- 8. PERSONNES sans badge actif (cas à traiter)
-- ============================================================
SELECT
    p.ID_PERSONNE,
    p.NOM || ' ' || p.PRENOM   AS "Personne",
    p.FONCTION,
    p.STATUT
FROM T_PERSONNE p
WHERE p.STATUT = 1
  AND NOT EXISTS (
      SELECT 1 FROM T_BADGE b
      WHERE b.ID_PERSONNE = p.ID_PERSONNE
        AND b.STATUT = 'ACTIF'
  )
ORDER BY p.FONCTION, p.NOM;

-- ============================================================
-- 9. RECHERCHE MULTI-CRITÈRES sur les accès
--    Scénario : rechercher "sécur" dans libellé/type/lieu
-- ============================================================
SELECT
    a.ID_ACCES,
    a.LIBELLE       AS "Point d accès",
    t.LIBELLE       AS "Type",
    l.LIBELLE       AS "Lieu"
FROM T_ACCES a
JOIN T_TYPE_ACCES t ON a.ID_TYPE = t.ID_TYPE
JOIN T_LIEU       l ON a.ID_LIEU = l.ID_LIEU
WHERE UPPER(a.LIBELLE) LIKE '%SECUR%'
   OR UPPER(t.LIBELLE) LIKE '%SECUR%'
   OR UPPER(l.LIBELLE) LIKE '%SECUR%';

-- ============================================================
-- 10. VÉRIFICATION CONTRAINTE MÉTIER :
--     Confirmer qu'un accès n'appartient qu'à un seul lieu
--     (doit retourner 0 ligne — sinon violation de contrainte)
-- ============================================================
SELECT a.ID_ACCES, COUNT(DISTINCT a.ID_LIEU) AS "Nb lieux"
FROM T_ACCES a
GROUP BY a.ID_ACCES
HAVING COUNT(DISTINCT a.ID_LIEU) > 1;
-- Résultat attendu : aucune ligne (contrainte respectée)
