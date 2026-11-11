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
INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction) 
VALUES ('LOT 01A', 47.525500, -18.910000, 150, 2, 'Brique'); 

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction) 
VALUES ('LOT 02B', 47.531200, -18.903400, 200, 3, 'Béton'); 

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction) 
VALUES ('LOT 03C', 47.514600, -18.915800, 120, 1, 'Bois'); 

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction) 
VALUES ('LOT 04D', 47.538900, -18.892100, 350, 4, 'Béton armé'); 

INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, type_construction) 
VALUES ('LOT 05E', 47.505200, -18.924500, 220, 2, 'Brique'); 
COMMIT;