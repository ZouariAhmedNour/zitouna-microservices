-- Copie de l'origine de l'huile : la page publique s'affiche sans appeler les autres services
ALTER TABLE certificats
    ADD COLUMN nom_producteur VARCHAR(100),
    ADD COLUMN nom_verger     VARCHAR(100),
    ADD COLUMN region         VARCHAR(100),
    ADD COLUMN variete        VARCHAR(30),
    ADD COLUMN date_recolte   DATE,
    ADD COLUMN moulin         VARCHAR(100),
    ADD COLUMN date_pressage  DATE,
    ADD COLUMN volume_litres  NUMERIC(10, 2);
