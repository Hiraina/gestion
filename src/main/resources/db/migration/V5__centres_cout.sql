CREATE TABLE centres_cout (
    id_centre_cout SERIAL PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    id_departement INTEGER NOT NULL,

    CONSTRAINT fk_centre_cout_departement
        FOREIGN KEY (id_departement)
        REFERENCES departements(id_departement)
        ON DELETE RESTRICT
);

INSERT INTO centres_cout (code, id_departement)
SELECT 'CC-RH', id_departement FROM departements WHERE nom = 'Ressources Humaines'
UNION ALL
SELECT 'CC-DIR', id_departement FROM departements WHERE nom = 'Direction'
UNION ALL
SELECT 'CC-FIN', id_departement FROM departements WHERE nom = 'Finance'
UNION ALL
SELECT 'CC-INFO', id_departement FROM departements WHERE nom = 'Informatique'
UNION ALL
SELECT 'CC-MKT', id_departement FROM departements WHERE nom = 'Marketing'
UNION ALL
SELECT 'CC-PROD', id_departement FROM departements WHERE nom = 'Production'
UNION ALL
SELECT 'CC-VTE', id_departement FROM departements WHERE nom = 'Ventes'
ON CONFLICT (code) DO NOTHING;

CREATE TABLE statut_demande_materiel (
    id_statut_demande_materiel SERIAL PRIMARY KEY,
    nom VARCHAR(30) NOT NULL UNIQUE
);

INSERT INTO statut_demande_materiel (nom) VALUES
('en_attente'),
('valide'),
('refuse'),
('transmis_finance'),
('validee_finance'),
('transmis_direction')
ON CONFLICT (nom) DO NOTHING;

CREATE TABLE demandes_materiel (
    id_demande SERIAL PRIMARY KEY,
    nom_demandeur VARCHAR(150) NOT NULL,
    id_poste INTEGER NOT NULL,
    id_departement INTEGER NOT NULL,
    id_centre_cout INTEGER NOT NULL,
    besoin TEXT NOT NULL,
    quantite INTEGER NOT NULL CHECK (quantite > 0),
    date_besoin DATE NOT NULL,
    motif TEXT NOT NULL,
    date_demande TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_statut_demande_materiel INTEGER NOT NULL,

    CONSTRAINT fk_demande_poste
        FOREIGN KEY (id_poste)
        REFERENCES postes(id_poste)
        ON DELETE RESTRICT,

    CONSTRAINT fk_demande_departement
        FOREIGN KEY (id_departement)
        REFERENCES departements(id_departement)
        ON DELETE RESTRICT,

    CONSTRAINT fk_demande_centre_cout
        FOREIGN KEY (id_centre_cout)
        REFERENCES centres_cout(id_centre_cout)
        ON DELETE RESTRICT,

    CONSTRAINT fk_demande_statut
        FOREIGN KEY (id_statut_demande_materiel)
        REFERENCES statut_demande_materiel(id_statut_demande_materiel)
        ON DELETE RESTRICT
);

-- Demandes de démonstration : un exemple par statut pour tester la liste Manager.
INSERT INTO demandes_materiel (
    nom_demandeur, id_poste, id_departement, id_centre_cout, besoin,
    quantite, date_besoin, motif, date_demande, id_statut_demande_materiel
)
SELECT exemples.demandeur, p.id_poste, d.id_departement, cc.id_centre_cout,
       exemples.besoin, exemples.quantite, CURRENT_DATE + exemples.jours_avant,
       exemples.cle_demo, CURRENT_TIMESTAMP - exemples.jours_apres * INTERVAL '1 day', s.id_statut_demande_materiel
FROM (VALUES
    ('Aina Rakoto', 'Informatique', 'Ordinateur portable', 2, 14, 1, 'DEMO-MAT-EN-ATTENTE', 'en_attente'),
    ('Mamy Randria', 'Ressources Humaines', 'Écran supplémentaire', 1, 10, 3, 'DEMO-MAT-TRANSMIS-FINANCE', 'transmis_finance'),
    ('Fara Ando', 'Marketing', 'Téléphone professionnel', 1, 21, 8, 'DEMO-MAT-VALIDEE-FINANCE', 'validee_finance'),
    ('Hery Naina', 'Production', 'Équipement de protection', 5, 7, 12, 'DEMO-MAT-TRANSMIS-DIRECTION', 'transmis_direction'),
    ('Lova Rabe', 'Ventes', 'Tablette professionnelle', 2, 30, 20, 'DEMO-MAT-VALIDE', 'valide'),
    ('Tiana Soa', 'Finance', 'Imprimante multifonction', 1, 18, 25, 'DEMO-MAT-REFUSE', 'refuse')
) AS exemples(demandeur, departement, besoin, quantite, jours_avant, jours_apres, cle_demo, statut)
JOIN departements d ON d.nom = exemples.departement
JOIN LATERAL (
    SELECT poste.id_poste
    FROM postes poste
    WHERE poste.id_departement = d.id_departement AND poste.actif = TRUE
    ORDER BY poste.id_poste
    LIMIT 1
) p ON TRUE
JOIN centres_cout cc ON cc.id_departement = d.id_departement
JOIN statut_demande_materiel s ON s.nom = exemples.statut
WHERE NOT EXISTS (
    SELECT 1 FROM demandes_materiel existante WHERE existante.motif = exemples.cle_demo
);
