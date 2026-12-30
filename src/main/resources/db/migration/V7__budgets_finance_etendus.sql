-- Enveloppes budgétaires de démonstration pour les postes actifs,
-- sur l'année courante et les quatre années suivantes.
INSERT INTO budgets_recrutement (
    id_poste,
    annee,
    nombre_postes,
    budget_annuel_par_personne,
    statut,
    id_validateur
)
SELECT
    p.id_poste,
    annees.annee,
    10,
    GREATEST(COALESCE(p.salaire_min, 2500000) * 12 * 2, 100000000),
    (SELECT sr.id_statut_recrutement
     FROM statut_recrutement sr
     WHERE sr.nom = 'valide'),
    (SELECT u.id_utilisateur
     FROM utilisateurs u
     WHERE LOWER(u.email) = 'finance@gmail.com'
     ORDER BY u.id_utilisateur
     LIMIT 1)
FROM postes p
CROSS JOIN LATERAL generate_series(
    EXTRACT(YEAR FROM CURRENT_DATE)::INTEGER,
    EXTRACT(YEAR FROM CURRENT_DATE)::INTEGER + 4
) AS annees(annee)
WHERE p.actif = TRUE
ON CONFLICT (id_poste, annee) DO NOTHING;
