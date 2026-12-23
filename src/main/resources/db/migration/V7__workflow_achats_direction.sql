-- La Direction statue après la validation financière et l'enregistrement du pro-forma.
INSERT INTO statut_demande_materiel (nom) VALUES ('refusee_direction')
ON CONFLICT (nom) DO NOTHING;

CREATE TABLE bons_commande (
    id_bon_commande SERIAL PRIMARY KEY,
    reference VARCHAR(30) NOT NULL UNIQUE,
    id_demande INTEGER NOT NULL UNIQUE REFERENCES demandes_materiel(id_demande) ON DELETE RESTRICT,
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
