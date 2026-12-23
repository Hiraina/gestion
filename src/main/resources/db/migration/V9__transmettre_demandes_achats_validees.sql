-- Les demandes déjà validées par la Finance attendent désormais la décision de la Direction.
UPDATE demandes_materiel
SET id_statut_demande_materiel = (
    SELECT id_statut_demande_materiel
    FROM statut_demande_materiel
    WHERE nom = 'transmis_direction'
)
WHERE id_statut_demande_materiel = (
    SELECT id_statut_demande_materiel
    FROM statut_demande_materiel
    WHERE nom = 'validee_finance'
);
