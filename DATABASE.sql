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