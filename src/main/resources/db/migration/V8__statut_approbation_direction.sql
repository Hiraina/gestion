-- Statut final après approbation d'une demande d'achat par la Direction.
INSERT INTO statut_demande_materiel (nom) VALUES ('validee_direction')
ON CONFLICT (nom) DO NOTHING;
