-- Nettoyage de l'offre Finance de démonstration et de ses données liées.
DELETE FROM contrat_travail
WHERE id_proposition IN (
    SELECT pr.id_proposition
    FROM propositions_embauche pr
    JOIN candidatures ca ON ca.id_candidature = pr.id_candidature
    JOIN candidats c ON c.id_candidat = ca.id_candidat
    JOIN offres_emploi o ON o.id_offre = ca.id_offre
    WHERE c.email = 'test.finance@mg.mg'
      AND o.titre = 'Offre test Developpeur backend'
      AND o.description = 'Test calcul finance'
);

DELETE FROM preparations_contrat
WHERE id_candidature IN (
    SELECT ca.id_candidature
    FROM candidatures ca
    JOIN candidats c ON c.id_candidat = ca.id_candidat
    JOIN offres_emploi o ON o.id_offre = ca.id_offre
    WHERE c.email = 'test.finance@mg.mg'
      AND o.titre = 'Offre test Developpeur backend'
      AND o.description = 'Test calcul finance'
);

DELETE FROM validations_financieres
WHERE id_proposition IN (
    SELECT pr.id_proposition
    FROM propositions_embauche pr
    JOIN candidatures ca ON ca.id_candidature = pr.id_candidature
    JOIN candidats c ON c.id_candidat = ca.id_candidat
    JOIN offres_emploi o ON o.id_offre = ca.id_offre
    WHERE c.email = 'test.finance@mg.mg'
      AND o.titre = 'Offre test Developpeur backend'
      AND o.description = 'Test calcul finance'
);

DELETE FROM propositions_embauche
WHERE id_candidature IN (
    SELECT ca.id_candidature
    FROM candidatures ca
    JOIN candidats c ON c.id_candidat = ca.id_candidat
    JOIN offres_emploi o ON o.id_offre = ca.id_offre
    WHERE c.email = 'test.finance@mg.mg'
      AND o.titre = 'Offre test Developpeur backend'
      AND o.description = 'Test calcul finance'
);

DELETE FROM entretiens
WHERE id_candidature IN (
    SELECT ca.id_candidature
    FROM candidatures ca
    JOIN candidats c ON c.id_candidat = ca.id_candidat
    JOIN offres_emploi o ON o.id_offre = ca.id_offre
    WHERE c.email = 'test.finance@mg.mg'
      AND o.titre = 'Offre test Developpeur backend'
      AND o.description = 'Test calcul finance'
);

DELETE FROM documents_candidature
WHERE id_candidature IN (
    SELECT ca.id_candidature
    FROM candidatures ca
    JOIN candidats c ON c.id_candidat = ca.id_candidat
    JOIN offres_emploi o ON o.id_offre = ca.id_offre
    WHERE c.email = 'test.finance@mg.mg'
      AND o.titre = 'Offre test Developpeur backend'
      AND o.description = 'Test calcul finance'
);

DELETE FROM candidatures
WHERE id_candidat IN (SELECT id_candidat FROM candidats WHERE email = 'test.finance@mg.mg')
  AND id_offre IN (
      SELECT id_offre FROM offres_emploi
      WHERE titre = 'Offre test Developpeur backend'
        AND description = 'Test calcul finance'
  );

DELETE FROM offres_emploi
WHERE titre = 'Offre test Developpeur backend'
  AND description = 'Test calcul finance'
  AND NOT EXISTS (
      SELECT 1 FROM candidatures ca WHERE ca.id_offre = offres_emploi.id_offre
  );

DELETE FROM candidats c
WHERE c.email = 'test.finance@mg.mg'
  AND NOT EXISTS (SELECT 1 FROM candidatures ca WHERE ca.id_candidat = c.id_candidat);
