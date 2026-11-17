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