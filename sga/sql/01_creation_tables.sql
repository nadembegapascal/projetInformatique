-- ============================================================
-- SYSTÈME DE GESTION D'ACCÈS (SGA) — ISGE-BF 2025-2026
-- Script 01 : Création des tables
-- Auteur    : Binôme 2
-- Date      : 2026
-- SGBD      : Oracle Express
-- ============================================================

-- Suppression des tables dans l'ordre inverse (contraintes FK)
BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE T_ACCES CASCADE CONSTRAINTS';       EXCEPTION WHEN OTHERS THEN NULL;
END;
/
BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE T_TYPE_ACCES CASCADE CONSTRAINTS';  EXCEPTION WHEN OTHERS THEN NULL;
END;
/
BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE T_BADGE CASCADE CONSTRAINTS';       EXCEPTION WHEN OTHERS THEN NULL;
END;
/
BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE T_LIEU CASCADE CONSTRAINTS';        EXCEPTION WHEN OTHERS THEN NULL;
END;
/
BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE T_PERSONNE CASCADE CONSTRAINTS';    EXCEPTION WHEN OTHERS THEN NULL;
END;
/

-- Suppression des séquences
BEGIN EXECUTE IMMEDIATE 'DROP SEQUENCE SEQ_PERSONNE'; EXCEPTION WHEN OTHERS THEN NULL; END;
/
BEGIN EXECUTE IMMEDIATE 'DROP SEQUENCE SEQ_LIEU';     EXCEPTION WHEN OTHERS THEN NULL; END;
/
BEGIN EXECUTE IMMEDIATE 'DROP SEQUENCE SEQ_TYPE_ACCES'; EXCEPTION WHEN OTHERS THEN NULL; END;
/
BEGIN EXECUTE IMMEDIATE 'DROP SEQUENCE SEQ_ACCES';    EXCEPTION WHEN OTHERS THEN NULL; END;
/

-- ============================================================
-- SÉQUENCES
-- ============================================================
CREATE SEQUENCE SEQ_PERSONNE   START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE;
CREATE SEQUENCE SEQ_LIEU       START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE;
CREATE SEQUENCE SEQ_TYPE_ACCES START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE;
CREATE SEQUENCE SEQ_ACCES      START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE;

-- ============================================================
-- TABLE T_PERSONNE
-- Partie commune : gestion des personnes
-- ============================================================
CREATE TABLE T_PERSONNE (
    ID_PERSONNE     NUMBER          NOT NULL,
    NOM             VARCHAR2(100)   NOT NULL,
    PRENOM          VARCHAR2(100)   NOT NULL,
    DATE_NAISSANCE  DATE,
    FONCTION        VARCHAR2(20)    NOT NULL
        CONSTRAINT CK_PERSONNE_FONCTION
            CHECK (FONCTION IN ('ETUDIANT','ENSEIGNANT','PERSONNEL','VISITEUR','SECURITE')),
    STATUT          NUMBER(1)       DEFAULT 1 NOT NULL
        CONSTRAINT CK_PERSONNE_STATUT
            CHECK (STATUT IN (0, 1)),
    DATE_CREATION   DATE            DEFAULT SYSDATE NOT NULL,
    DATE_MAJ        DATE,
    CONSTRAINT PK_PERSONNE PRIMARY KEY (ID_PERSONNE)
);

COMMENT ON TABLE  T_PERSONNE              IS 'Utilisateurs du système (étudiants, enseignants, personnel...)';
COMMENT ON COLUMN T_PERSONNE.ID_PERSONNE  IS 'Identifiant unique généré par séquence';
COMMENT ON COLUMN T_PERSONNE.STATUT       IS '1 = actif, 0 = inactif (suppression logique)';

-- ============================================================
-- TABLE T_BADGE  (carte Léo)
-- Partie commune : gestion des badges
-- ============================================================
CREATE TABLE T_BADGE (
    NUM_BADGE       VARCHAR2(50)    NOT NULL,
    DATE_EMISSION   DATE            NOT NULL,
    DATE_EXPIRATION DATE,
    STATUT          VARCHAR2(10)    NOT NULL
        CONSTRAINT CK_BADGE_STATUT
            CHECK (STATUT IN ('ACTIF','SUSPENDU','EXPIRE','REVOQUE')),
    ID_PERSONNE     NUMBER          NOT NULL,
    DATE_SUPPRESSION DATE,
    MOTIF_SUPPRESSION VARCHAR2(500),
    CONSTRAINT PK_BADGE     PRIMARY KEY (NUM_BADGE),
    CONSTRAINT FK_BADGE_PERS FOREIGN KEY (ID_PERSONNE)
        REFERENCES T_PERSONNE(ID_PERSONNE)
);

COMMENT ON TABLE  T_BADGE               IS 'Badges numériques (cartes Léo) associés aux personnes';
COMMENT ON COLUMN T_BADGE.NUM_BADGE     IS 'Numéro unique du badge';
COMMENT ON COLUMN T_BADGE.STATUT        IS 'ACTIF | SUSPENDU | EXPIRE | REVOQUE';

-- ============================================================
-- TABLE T_LIEU
-- Partie commune : gestion des lieux
-- ============================================================
CREATE TABLE T_LIEU (
    ID_LIEU         NUMBER          NOT NULL,
    LIBELLE         VARCHAR2(200)   NOT NULL,
    EMPLACEMENT     VARCHAR2(200),
    HORAIRE_OUV     VARCHAR2(200),
    MAX_SIMULTANE   NUMBER          DEFAULT 0,
    STATUT          VARCHAR2(10)    DEFAULT 'OUVERT' NOT NULL
        CONSTRAINT CK_LIEU_STATUT
            CHECK (STATUT IN ('OUVERT','FERME')),
    DATE_CREATION   DATE            DEFAULT SYSDATE NOT NULL,
    CONSTRAINT PK_LIEU PRIMARY KEY (ID_LIEU)
);

COMMENT ON TABLE  T_LIEU              IS 'Zones physiques du bâtiment (salles, labos, parking...)';
COMMENT ON COLUMN T_LIEU.MAX_SIMULTANE IS '0 = illimité';

-- ============================================================
-- TABLE T_TYPE_ACCES
-- Sujet 1 : types de points d'accès
-- ============================================================
CREATE TABLE T_TYPE_ACCES (
    ID_TYPE     NUMBER          NOT NULL,
    LIBELLE     VARCHAR2(100)   NOT NULL,
    DESCRIPTION VARCHAR2(500),
    CONSTRAINT PK_TYPE_ACCES  PRIMARY KEY (ID_TYPE),
    CONSTRAINT UK_TYPE_LIBELLE UNIQUE (LIBELLE)
);

COMMENT ON TABLE  T_TYPE_ACCES         IS 'Types de points d accès : Porte, Barrière, Portillon, Parking, Ascenseur...';
COMMENT ON COLUMN T_TYPE_ACCES.LIBELLE IS 'Libellé unique du type (Porte, Barrière, etc.)';

-- ============================================================
-- TABLE T_ACCES
-- Sujet 1 : points d'accès physiques
-- Contrainte métier : 1 accès → 1 seul lieu (FK obligatoire)
-- ============================================================
CREATE TABLE T_ACCES (
    ID_ACCES    NUMBER          NOT NULL,
    LIBELLE     VARCHAR2(200)   NOT NULL,
    DESCRIPTION VARCHAR2(500),
    ID_TYPE     NUMBER          NOT NULL,
    ID_LIEU     NUMBER          NOT NULL,
    DATE_CREATION DATE          DEFAULT SYSDATE NOT NULL,
    CONSTRAINT PK_ACCES         PRIMARY KEY (ID_ACCES),
    CONSTRAINT FK_ACCES_TYPE    FOREIGN KEY (ID_TYPE)
        REFERENCES T_TYPE_ACCES(ID_TYPE),
    CONSTRAINT FK_ACCES_LIEU    FOREIGN KEY (ID_LIEU)
        REFERENCES T_LIEU(ID_LIEU)
);

COMMENT ON TABLE  T_ACCES           IS 'Points d accès physiques du bâtiment';
COMMENT ON COLUMN T_ACCES.ID_LIEU   IS 'Un accès n appartient qu à un seul lieu (contrainte métier)';

-- ============================================================
-- INDEX pour les recherches fréquentes
-- ============================================================
CREATE INDEX IDX_ACCES_TYPE  ON T_ACCES(ID_TYPE);
CREATE INDEX IDX_ACCES_LIEU  ON T_ACCES(ID_LIEU);
CREATE INDEX IDX_BADGE_PERS  ON T_BADGE(ID_PERSONNE);
CREATE INDEX IDX_PERS_NOM    ON T_PERSONNE(NOM, PRENOM);

-- ============================================================
-- TRIGGER : empêche d'avoir 2 badges ACTIF pour une même personne
-- ============================================================
CREATE OR REPLACE TRIGGER TRG_BADGE_UNICITE_ACTIF
    BEFORE INSERT OR UPDATE ON T_BADGE
    FOR EACH ROW
DECLARE
    v_count NUMBER;
BEGIN
    IF :NEW.STATUT = 'ACTIF' THEN
        SELECT COUNT(*) INTO v_count
        FROM   T_BADGE
        WHERE  ID_PERSONNE = :NEW.ID_PERSONNE
          AND  STATUT       = 'ACTIF'
          AND  NUM_BADGE   <> :NEW.NUM_BADGE;

        IF v_count > 0 THEN
            RAISE_APPLICATION_ERROR(-20001,
                'Une personne ne peut avoir qu un seul badge ACTIF à la fois.');
        END IF;
    END IF;
END;
/

-- ============================================================
-- TRIGGER : mise à jour automatique de DATE_MAJ sur T_PERSONNE
-- ============================================================
CREATE OR REPLACE TRIGGER TRG_PERSONNE_DATE_MAJ
    BEFORE UPDATE ON T_PERSONNE
    FOR EACH ROW
BEGIN
    :NEW.DATE_MAJ := SYSDATE;
END;
/

COMMIT;

PROMPT '==> Tables créées avec succès.';
