(function () {
  function base() {
    var meta = document.querySelector('meta[name="context-path"]');
    return (meta ? meta.content : '/') .replace(/\/$/, '') + '/api/direction/achats';
  }
  function esc(value) {
    return String(value == null || value === '' ? '—' : value).replace(/[&<>"']/g, function (c) {
      return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c];
    });
  }
  function money(value) {
    return value == null ? '—' : new Intl.NumberFormat('fr-FR', { maximumFractionDigits: 0 }).format(value) + ' Ar';
  }
  function date(value) { return value ? new Date(value).toLocaleDateString('fr-FR') : '—'; }
  function init() {
    var tbody = document.getElementById('achat-direction-tbody');
    if (!tbody) return;
    fetch(base()).then(function (r) { if (!r.ok) throw new Error('Chargement impossible (HTTP ' + r.status + ').'); return r.json(); })
      .then(function (rows) {
        document.getElementById('achat-direction-count').textContent = rows.length + ' demande(s) en attente';
        tbody.innerHTML = rows.length ? rows.map(function (d) {
          return '<tr><td class="ref">DEM-' + esc(String(d.id).padStart(3, '0')) + '</td><td>' + esc(d.demandeur) + '<br><small>' + esc(d.departement) + '</small></td><td>' + esc(d.besoin) + '<br><small>' + esc(d.motif) + '</small></td><td>' + esc(d.fournisseur) + '</td><td class="num">' + esc(d.quantite) + '</td><td class="num">' + money(d.montantTotal) + '</td><td>' + date(d.dateBesoin) + '</td><td><a class="ui-btn ui-btn-outline ui-btn-sm" data-page="achat-detail" data-id="' + esc(d.id) + '" href="#page=achat-detail&id=' + encodeURIComponent(d.id) + '">Consulter</a></td></tr>';
        }).join('') : '<tr><td colspan="8">Aucune demande d’achat en attente.</td></tr>';
      }).catch(function (e) { tbody.innerHTML = '<tr><td colspan="8">' + esc(e.message) + '</td></tr>'; });

    fetch(base() + '/bons-commande').then(function (r) { if (!r.ok) throw new Error('Chargement impossible.'); return r.json(); })
      .then(function (rows) {
        document.getElementById('bons-commande-count').textContent = rows.length + ' bon(s) de commande';
        document.getElementById('bons-commande-tbody').innerHTML = rows.length ? rows.map(function (b) {
          return '<tr><td class="ref">' + esc(b.reference) + '</td><td>DEM-' + esc(String(b.idDemande).padStart(3, '0')) + '</td><td>' + esc(b.demandeur) + '</td><td>' + esc(b.besoin) + ' · ' + esc(b.quantite) + '</td><td>' + esc(b.fournisseur) + '</td><td class="num">' + money(b.prixUnitaire) + '</td><td class="num">' + money(b.montantTotal) + '</td><td>' + date(b.dateCreation) + '</td></tr>';
        }).join('') : '<tr><td colspan="8">Aucun bon de commande émis.</td></tr>';
      }).catch(function () { document.getElementById('bons-commande-tbody').innerHTML = '<tr><td colspan="8">Impossible de charger les bons de commande.</td></tr>'; });

  }

  function initDetail(id) {
    if (!id || !document.getElementById('achat-detail-title')) return;
    function display(elementId, value) {
      var node = document.getElementById(elementId);
      if (node) node.textContent = value == null || value === '' ? '—' : value;
    }
    fetch(base() + '/' + encodeURIComponent(id)).then(function (r) {
      if (!r.ok) throw new Error('Demande introuvable ou déjà traitée.');
      return r.json();
    }).then(function (d) {
      display('achat-detail-title', 'Demande DEM-' + String(d.id).padStart(3, '0'));
      display('achat-detail-ref', 'DEM-' + String(d.id).padStart(3, '0'));
      display('achat-detail-demandeur', d.demandeur);
      display('achat-detail-poste', (d.poste || '—') + ' / ' + (d.departement || '—'));
      display('achat-detail-centre', d.centreCout);
      display('achat-detail-besoin', d.besoin);
      display('achat-detail-quantite', d.quantite);
      display('achat-detail-motif', d.motif);
      display('achat-detail-date', date(d.dateBesoin));
      display('achat-detail-fournisseur', d.fournisseur);
      display('achat-detail-prix', money(d.prixUnitaire));
      display('achat-detail-total', money(d.montantTotal));
    }).catch(function (error) {
      display('achat-detail-title', 'Demande indisponible');
      var feedback = document.getElementById('achat-detail-feedback');
      feedback.hidden = false; feedback.textContent = error.message;
      document.querySelectorAll('[data-achat-decision]').forEach(function (button) { button.disabled = true; });
    });

    var page = document.querySelector('.ui-page');
    if (!page || page.dataset.decisionBound === '1') return;
    page.dataset.decisionBound = '1';
    page.addEventListener('click', function (event) {
      var button = event.target.closest('button[data-achat-decision]');
      if (!button) return;
      if (!window.confirm(button.dataset.achatDecision === 'valider' ? 'Approuver cette demande et émettre le bon de commande ?' : 'Refuser cette demande ?')) return;
      button.disabled = true;
      fetch(base() + '/' + encodeURIComponent(id) + '/decision', {
        method: 'POST', headers: { 'Content-Type': 'application/json', Accept: 'application/json' },
        body: JSON.stringify({ decision: button.dataset.achatDecision })
      }).then(function (r) { return r.json().catch(function () { return {}; }).then(function (d) { if (!r.ok) throw new Error(d.message || 'Décision impossible.'); return d; }); })
        .then(function (d) {
          var feedback = document.getElementById('achat-direction-feedback');
          if (!feedback) feedback = document.getElementById('achat-detail-feedback');
          feedback.hidden = false;
          feedback.textContent = d.bonCommande ? 'Demande approuvée. Bon de commande ' + d.bonCommande + ' émis.' : 'Demande refusée.';
          document.querySelectorAll('[data-achat-decision]').forEach(function (action) { action.disabled = true; });
          window.setTimeout(function () { window.location.hash = 'page=achats'; }, 1200);
        }).catch(function (e) { button.disabled = false; window.alert(e.message); });
    });
  }
  document.addEventListener('pageLoaded', function (event) {
    if (!event.detail) return;
    if (event.detail.page === 'achats') init();
    if (event.detail.page === 'achat-detail') initDetail(event.detail.id);
  });
})();
