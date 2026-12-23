(function () {
  function fmt(v) {
    if (v == null) return '—';
    return new Intl.NumberFormat('fr-FR', { style: 'currency', currency: 'MGA', minimumFractionDigits: 0, maximumFractionDigits: 0 }).format(v).replace('Ar', '').trim() + ' Ar';
  }
  function $ (id) { return document.getElementById(id); }
  function api(path) { return appBaseUrl() + 'api/finance/' + path; }
  function post(path, body, ok, fail) {
    fetch(api(path), {
      method: 'POST', headers: { 'Content-Type': 'application/json', Accept: 'application/json' }, body: JSON.stringify(body)
    }).then(function (r) { return r.json().catch(function () { return {}; }).then(function (d) {
      if (!r.ok) throw new Error(d.message || 'Erreur.'); ok(d);
    }).catch(function (e) { fail(e.message); }); });
  }
  function say(box, msg, ok) {
    box.hidden = !msg; box.textContent = msg || '';
    box.style.background = ok ? 'var(--success-bg)' : 'var(--orange-50)';
    box.style.borderLeftColor = ok ? 'var(--success)' : 'var(--orange)';
    box.style.color = ok ? 'var(--success)' : '#5c3d00';
  }

  function initDemandesMateriel() {
    var tbody = $('da-tbody'), countEl = $('da-demand-count'), countFoot = $('da-demand-count-foot');
    if (!tbody) return;
    function err(msg) {
      tbody.innerHTML = '<tr><td colspan="9" style="color:#b00020;padding:12px">' + msg + '</td></tr>';
      if (countEl) countEl.textContent = msg; if (countFoot) countFoot.textContent = '';
    }
    fetch(api('demandes-materiel')).then(function (r) {
      if (!r.ok) throw new Error('Erreur serveur : ' + r.status); return r.json();
    }).then(function (list) {
      tbody.innerHTML = '';
      if (!list || !list.length) { err('Aucune demande d’achat en attente.'); if (countEl) countEl.textContent = 'Aucune demande en attente'; if (countFoot) countFoot.textContent = '0 demande'; return; }
      list.forEach(function (d) {
        var tr = document.createElement('tr');
        tr.innerHTML = '<td class="ref">DEM-' + String(d.id).padStart(3, '0') + '</td>' +
          '<td>' + (d.demandeur || '—') + '</td>' +
          '<td>' + (d.poste || '—') + '<br><small>' + (d.departement || '—') + '</small></td>' +
          '<td>' + (d.besoin || '—') + '</td>' +
          '<td class="num">' + (d.quantite || 1) + '</td>' +
          '<td class="num">' + fmt(d.prixUnitaire) + '</td>' +
          '<td class="num">' + fmt(d.montantTotal) + '</td>' +
          '<td><span class="ui-badge is-pending">' + (d.statut || 'En attente') + '</span></td>' +
          '<td><a href="#page=examen-proforma&id=' + d.id + '" data-page="examen-proforma" data-id="' + d.id + '" class="ui-btn ui-btn-outline ui-btn-sm">Examiner</a></td>';
        tbody.appendChild(tr);
      });
      if (countEl) countEl.textContent = list.length + ' demande(s) à examiner';
      if (countFoot) countFoot.textContent = list.length + ' demande(s)';
    }).catch(function (e) { console.error(e); err('Impossible de charger les demandes : ' + e.message); });
  }

  function initExamenProforma(idDemande) {
    if (!idDemande) return;
    fetch(api('demandes-materiel/' + encodeURIComponent(idDemande))).then(function (r) { return r.json(); }).then(function (d) {
      $('da-exam-title').textContent = 'Examen — DEM-' + String(d.id || idDemande).padStart(3, '0');
      $('da-ref').textContent = 'DEM-' + String(d.id || idDemande).padStart(3, '0');
      $('da-demandeur').textContent = d.demandeur || '—';
      $('da-poste').textContent = d.poste || '—';
      $('da-centreCout').textContent = d.centreCout || '—';
      $('da-besoin').textContent = d.besoin || '—';
      $('da-quantite').textContent = d.quantite || 1;
      $('da-motif').textContent = d.motif || '—';
      $('da-dateBesoin').textContent = d.dateBesoin || '—';

      var form = $('da-form'), box = $('da-feedback'), proformaBox = $('da-proforma-box'), btn = $('da-btn-decision');

      var proformaBtn = document.createElement('button');
      proformaBtn.type = 'button'; proformaBtn.className = 'ui-btn ui-btn-primary';
      proformaBtn.textContent = 'Enregistrer le pro-forma';
      proformaBtn.style.marginTop = '12px';
      proformaBox.appendChild(proformaBtn);

      if (d.statut === 'transmis_direction') {
        form.querySelector('.ui-choices').hidden = true;
        btn.hidden = true;
        proformaBox.style.display = 'block';
        say(box, 'Demande déjà transmise à la Direction. Vous pouvez compléter le pro-forma ci-dessous.', true);
      } else {
        proformaBox.style.display = 'none';
        proformaBtn.style.display = 'none';
        form.querySelectorAll('input[name="da-decision"]').forEach(function (r) {
          r.addEventListener('change', function () {
            var show = r.checked && r.value === 'valider';
            proformaBox.style.display = show ? 'block' : 'none';
            proformaBtn.style.display = show ? 'inline-flex' : 'none';
          });
        });
      }

      form.addEventListener('submit', function (e) {
        e.preventDefault();
        var decision = form.querySelector('input[name="da-decision"]:checked');
        if (!decision) { say(box, 'Veuillez sélectionner une décision.', false); return; }
        btn.disabled = true;
        post('demandes-materiel/' + idDemande + '/decision', { decision: decision.value }, function () {
          say(box, decision.value === 'valider' ? 'Demande validée par la Finance et transmise à la Direction. Vous pouvez compléter le pro-forma ci-dessous.' : 'Demande refusée.', true);
          form.querySelector('.ui-choices').hidden = true;
          btn.hidden = true;
          if (decision.value === 'valider') {
            proformaBox.style.display = 'block';
            proformaBtn.style.display = 'inline-flex';
          }
          btn.disabled = false;
        }, function (m) { say(box, 'Erreur : ' + m, false); btn.disabled = false; });
      });

      proformaBtn.addEventListener('click', function () {
        var fournisseur = $('da-fournisseur').value, prixUnitaire = $('da-prixUnitaire').value;
        if (!fournisseur || !prixUnitaire) { say(box, 'Fournisseur et prix unitaire requis.', false); return; }
        proformaBtn.disabled = true;
        post('demandes-materiel/' + idDemande + '/proforma', { fournisseur: fournisseur, prixUnitaire: prixUnitaire }, function () {
          say(box, 'Pro-forma enregistré. La demande est déjà en attente de décision par la Direction.', true);
          proformaBtn.disabled = true;
          window.setTimeout(function () { window.location.hash = 'page=demandes-materiel'; }, 900);
        }, function (m) { say(box, 'Erreur : ' + m, false); proformaBtn.disabled = false; });
      });
    }).catch(function (e) {
      $('da-exam-title').textContent = 'Examen — erreur';
      $('da-ref').textContent = 'Erreur : ' + e.message;
    });
  }

  function run() {
    var hash = window.location.hash || '';
    var page = hash.match(/page=([^&]+)/);
    var id = hash.match(/id=([^&]+)/);
    page = page ? decodeURIComponent(page[1]) : ''; id = id ? decodeURIComponent(id[1]) : '';
    if (page === 'demandes-materiel') initDemandesMateriel();
    if (page === 'examen-proforma') initExamenProforma(id);
  }
  document.addEventListener('pageLoaded', function (e) {
    if (!e.detail) return;
    if (e.detail.page === 'demandes-materiel') initDemandesMateriel();
    if (e.detail.page === 'examen-proforma') initExamenProforma(e.detail.id);
  });
  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', run);
  else run();
})();
