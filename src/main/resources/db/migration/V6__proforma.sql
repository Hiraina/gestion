-- Migration Flyway V6 : champs pro-forma fournisseur sur les demandes d'achat (materiel)
ALTER TABLE demandes_materiel
    ADD COLUMN prix_unitaire NUMERIC(14, 2),
    ADD COLUMN montant_total NUMERIC(14, 2),
    ADD COLUMN fournisseur VARCHAR(200),
    ADD COLUMN date_proforma TIMESTAMP;
