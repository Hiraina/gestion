DELETE FROM besoins
WHERE (nom_manager_demandeur = 'Manager Demo'
       AND motif = 'Besoin valide finance'
       AND competance = 'Competence demo')
   OR (nom_manager_demandeur = 'TEST RH - Brouillon'
       AND motif = 'Demande temporaire pour tester la préparation d’une offre côté RH.')
   OR (nom_manager_demandeur = 'M. Dubois'
       AND date_souhaitee = DATE '2026-11-01'
       AND motif = 'Renfort equipe developpement backend');
