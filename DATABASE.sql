-- create user hetra identified by setra
grant dba to hetra;

CREATE TABLE batiment(
    lot VARCHAR(10),
    longitude NUMBER(9,6),
    latitude NUMBER(9,6),
    surfacebatie int,
    nombre_etage int,
    hetra int,
    type_construction VARCHAR(20)
);

select lot,longitude,latitude,surfacebatie,nombre_etage,type_construction FROM batiment;
INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction, id_commune)
VALUES ('LOT 06F', 47.519800, -18.907200, 180, 2, 'Brique', 2);

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction, id_commune)
VALUES ('LOT 07G', 47.534400, -18.898700, 260, 3, 'Béton', 1);

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction, id_commune)
VALUES ('LOT 08H', 47.510300, -18.919600, 95, 1, 'Bois', 3);

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction, id_commune)
VALUES ('LOT 09J', 47.542100, -18.911400, 410, 5, 'Béton armé', 1);

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction, id_commune)
VALUES ('LOT 10K', 47.527700, -18.926300, 140, 2, 'Brique', 2);

COMMIT;
CREATE TABLE commune (
    id            NUMBER PRIMARY KEY,
    nom_commune   VARCHAR2(50) NOT NULL
);


CREATE TABLE quartier (
    nom       VARCHAR2(50) NOT NULL,
    points    NUMBER NOT NULL,            -- ordre de tracé des points
    latitude  NUMBER(9,6) NOT NULL,
    longitude NUMBER(9,6) NOT NULL,
    CONSTRAINT pk_quartier PRIMARY KEY (nom, points)
);


ALTER TABLE batiment ADD CONSTRAINT pk_batiment PRIMARY KEY (lot);

CREATE TABLE etage_batiment (
    lot          VARCHAR2(10) NOT NULL REFERENCES batiment(lot) ON DELETE CASCADE,
    numero_etage NUMBER NOT NULL,
    surface      NUMBER NOT NULL,
    CONSTRAINT pk_etage_batiment PRIMARY KEY (lot, numero_etage)
);

INSERT INTO commune (id, nom_commune) VALUES (1, 'Antananarivo Renivohitra');
INSERT INTO commune (id, nom_commune) VALUES (2, 'Ambohidratrimo');
INSERT INTO commune (id, nom_commune) VALUES (3, 'Antsirabe I');

COMMIT;

INSERT INTO quartier VALUES ('Amparibe', 1, -18.916385, 47.52413);
INSERT INTO quartier VALUES ('Amparibe', 2, -18.914701, 47.524184);
INSERT INTO quartier VALUES ('Amparibe', 3, -18.912975, 47.525611);
INSERT INTO quartier VALUES ('Amparibe', 4, -18.912295, 47.52618);
INSERT INTO quartier VALUES ('Amparibe', 5, -18.911899, 47.526555);
INSERT INTO quartier VALUES ('Amparibe', 6, -18.911656, 47.526823);
INSERT INTO quartier VALUES ('Amparibe', 7, -18.912447, 47.526823);
INSERT INTO quartier VALUES ('Amparibe', 8, -18.913259, 47.527188);
INSERT INTO quartier VALUES ('Amparibe', 9, -18.913696, 47.527703);
INSERT INTO quartier VALUES ('Amparibe', 10, -18.913797, 47.527939);
INSERT INTO quartier VALUES ('Amparibe', 11, -18.914366, 47.527928);
INSERT INTO quartier VALUES ('Amparibe', 12, -18.914904, 47.527499);
INSERT INTO quartier VALUES ('Amparibe', 13, -18.915442, 47.527338);
INSERT INTO quartier VALUES ('Amparibe', 14, -18.915827, 47.527596);
INSERT INTO quartier VALUES ('Amparibe', 15, -18.916142, 47.527564);
INSERT INTO quartier VALUES ('Amparibe', 16, -18.916335, 47.527156);
INSERT INTO quartier VALUES ('Amparibe', 17, -18.916193, 47.526416);
INSERT INTO quartier VALUES ('Amparibe', 18, -18.916274, 47.526115);
INSERT INTO quartier VALUES ('Amparibe', 19, -18.916436, 47.5253);

INSERT INTO quartier VALUES ('Anosy 1', 1, -18.917877, 47.522972);
INSERT INTO quartier VALUES ('Anosy 1', 2, -18.918507, 47.521802);
INSERT INTO quartier VALUES ('Anosy 1', 3, -18.919207, 47.522017);
INSERT INTO quartier VALUES ('Anosy 1', 4, -18.920668, 47.521727);
INSERT INTO quartier VALUES ('Anosy 1', 5, -18.921836, 47.521212);
INSERT INTO quartier VALUES ('Anosy 1', 6, -18.921541, 47.522757);
INSERT INTO quartier VALUES ('Anosy 1', 7, -18.921541, 47.523766);
INSERT INTO quartier VALUES ('Anosy 1', 8, -18.919308, 47.523583);
INSERT INTO quartier VALUES ('Anosy 1', 9, -18.91808, 47.523315);

INSERT INTO quartier VALUES ('Anosy 2', 1, -18.918842, 47.521309);
INSERT INTO quartier VALUES ('Anosy 2', 2, -18.920009, 47.52);
INSERT INTO quartier VALUES ('Anosy 2', 3, -18.920912, 47.519013);
INSERT INTO quartier VALUES ('Anosy 2', 4, -18.921663, 47.519571);
INSERT INTO quartier VALUES ('Anosy 2', 5, -18.921795, 47.520686);
INSERT INTO quartier VALUES ('Anosy 2', 6, -18.921663, 47.520944);
INSERT INTO quartier VALUES ('Anosy 2', 7, -18.920171, 47.521437);
INSERT INTO quartier VALUES ('Anosy 2', 8, -18.919055, 47.521684);

INSERT INTO quartier VALUES ('Mahamasina', 1, -18.916446, 47.524152);
INSERT INTO quartier VALUES ('Mahamasina', 2, -18.916538, 47.525353);
INSERT INTO quartier VALUES ('Mahamasina', 3, -18.916406, 47.526158);
INSERT INTO quartier VALUES ('Mahamasina', 4, -18.917258, 47.527145);
INSERT INTO quartier VALUES ('Mahamasina', 5, -18.917532, 47.528315);
INSERT INTO quartier VALUES ('Mahamasina', 6, -18.918162, 47.529227);
INSERT INTO quartier VALUES ('Mahamasina', 7, -18.921064, 47.528347);
INSERT INTO quartier VALUES ('Mahamasina', 8, -18.921825, 47.527564);
INSERT INTO quartier VALUES ('Mahamasina', 9, -18.921369, 47.524806);
INSERT INTO quartier VALUES ('Mahamasina', 10, -18.919907, 47.523948);
INSERT INTO quartier VALUES ('Mahamasina', 11, -18.917756, 47.523755);

COMMIT;


CREATE TABLE classe(
    id_classe VARCHAR(7),
    valeur VARCHAR(50)
);

CREATE TABLE type_batiment(
    id_type VARCHAR(7),
    type VARCHAR(50)
);

CREATE TABLE configClass(
    id_config_class VARCHAR(7),
    id_classe VARCHAR(7),
    id_type_batiment VARCHAR(7),
    surface_batie_min NUMBER(9,6),
    surface_batie_max NUMBER(9,6)
);

select configClass.id_config_class, configClass.id_classe,configClass.id_type_batiment,configClass.surface_batie_min,configClass.surface_batie_max,classe.valeur,type_batiment.type
from configClass
join classe
on classe.id_classe = configClass.id_classe
join type_batiment
on type_batiment.id_type = configClass.id_type_batiment;


CREATE SEQUENCE seq_type_batiment START WITH 1 INCREMENT BY 1 ;
CREATE SEQUENCE seq_classe        START WITH 1 INCREMENT BY 1 ;
CREATE SEQUENCE seq_config_class  START WITH 1 INCREMENT BY 1 ;

INSERT INTO type_batiment (id_type, type) VALUES ('TB' || seq_type_batiment.NEXTVAL, 'Bois');      -- TB1
INSERT INTO type_batiment (id_type, type) VALUES ('TB' || seq_type_batiment.NEXTVAL, 'Brique');    -- TB2
INSERT INTO type_batiment (id_type, type) VALUES ('TB' || seq_type_batiment.NEXTVAL, 'Parpaing');  -- TB3
COMMIT;

-- 1. Ajouter la nouvelle colonne
ALTER TABLE batiment ADD id_type_batiment VARCHAR2(7);

-- 2. Reprendre les valeurs existantes
UPDATE batiment SET id_type_batiment = (SELECT id_type FROM type_batiment WHERE type = 'Bois')
 WHERE type_construction = 'Bois';
UPDATE batiment SET id_type_batiment = (SELECT id_type FROM type_batiment WHERE type = 'Brique')
 WHERE type_construction = 'Brique';
UPDATE batiment SET id_type_batiment = (SELECT id_type FROM type_batiment WHERE type = 'Parpaing')
 WHERE type_construction IN ('Béton', 'Béton armé', 'Parpaing');
COMMIT;

-- 3. Contraintes
ALTER TABLE batiment MODIFY id_type_batiment NOT NULL;
ALTER TABLE batiment ADD CONSTRAINT fk_batiment_type
    FOREIGN KEY (id_type_batiment) REFERENCES type_batiment(id_type);

-- 4. Supprimer l'ancienne colonne
ALTER TABLE batiment DROP COLUMN type_construction;




-- ===== 1. Corriger type_batiment : TB2,TB3,TB4 -> TB1,TB2,TB3 =====
ALTER TABLE batiment    DISABLE CONSTRAINT fk_batiment_type;
-- (si le nom diffère : SELECT constraint_name FROM user_constraints WHERE table_name='BATIMENT';)

UPDATE type_batiment SET id_type = 'TB1' WHERE id_type = 'TB2';
UPDATE type_batiment SET id_type = 'TB2' WHERE id_type = 'TB3';
UPDATE type_batiment SET id_type = 'TB3' WHERE id_type = 'TB4';

UPDATE batiment SET id_type_batiment = 'TB1' WHERE id_type_batiment = 'TB2';
UPDATE batiment SET id_type_batiment = 'TB2' WHERE id_type_batiment = 'TB3';
UPDATE batiment SET id_type_batiment = 'TB3' WHERE id_type_batiment = 'TB4';
COMMIT;

ALTER TABLE batiment ENABLE CONSTRAINT fk_batiment_type;

ALTER TABLE batiment ENABLE CONSTRAINT fk_batiment_type;

-- Séquence : la prochaine valeur sera TB4
DROP SEQUENCE seq_type_batiment;
CREATE SEQUENCE seq_type_batiment START WITH 4 INCREMENT BY 1 NOCACHE;
COMMIT;

-- ===== 2. Recréer les séquences classe / configClass =====
DROP SEQUENCE seq_classe;
DROP SEQUENCE seq_config_class;
CREATE SEQUENCE seq_classe       START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE seq_config_class START WITH 1 INCREMENT BY 1 NOCACHE;

-- ===== 3. Table classe =====
INSERT INTO classe (id_classe, valeur) VALUES ('C' || seq_classe.NEXTVAL, 'Sahirana');      -- C1
INSERT INTO classe (id_classe, valeur) VALUES ('C' || seq_classe.NEXTVAL, 'Moyen');      -- C2
INSERT INTO classe (id_classe, valeur) VALUES ('C' || seq_classe.NEXTVAL, 'Aisée');  -- C3

-- ===== 4. Table configClass =====
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C1', 'TB1', 0,   30);   
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C1', 'TB2', 0,   20);   
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C2', 'TB1', 30,  200);  
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C2', 'TB2', 20,  150);  
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C3', 'TB1', 200, NULL); 
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C3', 'TB2', 150, NULL); 
INSERT INTO configClass VALUES ('CC' || seq_config_class.NEXTVAL, 'C3', 'TB3', 0,   NULL); 
COMMIT;

SELECT * FROM type_batiment;
SELECT * FROM configClass;


-- SELECT 



ALTER TABLE type_batiment ADD coeff_etage NUMBER(5,2);

UPDATE type_batiment SET coeff_etage = 0 WHERE type = 'Bois';      -- remplace 0 par ton coefficient
UPDATE type_batiment SET coeff_etage = 0 WHERE type = 'Brique';    -- idem
UPDATE type_batiment SET coeff_etage = 0 WHERE type = 'Parpaing';  -- idem
COMMIT;