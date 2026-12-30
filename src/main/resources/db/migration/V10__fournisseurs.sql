-- Migration V10 : table fournisseurs et lien FK sur demandes_materiel
CREATE TABLE IF NOT EXISTS fournisseurs (
    id_fournisseur SERIAL PRIMARY KEY,
    libelle VARCHAR(200) NOT NULL,
    email VARCHAR(200),
    telephone VARCHAR(50),
    adresse TEXT,
    contact VARCHAR(200),
    actif BOOLEAN NOT NULL DEFAULT TRUE,
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE demandes_materiel
    ALTER COLUMN fournisseur DROP DEFAULT,
    ALTER COLUMN fournisseur TYPE INTEGER USING NULL,
    ADD CONSTRAINT fk_demandes_materiel_fournisseur
        FOREIGN KEY (fournisseur) REFERENCES fournisseurs(id_fournisseur);
