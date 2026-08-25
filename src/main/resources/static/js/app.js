// Poulailler — comportement partagé des modales (aucun backend : pure démo d'interface)

function openModal(id) {
  var el = document.getElementById(id);
  if (!el) return;
  el.classList.add('open');
  document.body.style.overflow = 'hidden';
}

function closeModal(id) {
  var el = document.getElementById(id);
  if (!el) return;
  el.classList.remove('open');
  document.body.style.overflow = '';
}

function openModifierParametre(button) {
  if (!button) return;
  var code = button.getAttribute('data-code');
  var id = button.getAttribute('data-id');
  var libelle = button.getAttribute('data-libelle') || '';
  var form = document.getElementById('form-modifier-parametre');
  var input = document.getElementById('modifier-parametre-libelle');
  if (!code || !id || !form || !input) return;

  form.setAttribute('action', '/parametres/' + encodeURIComponent(code) + '/' + encodeURIComponent(id) + '/modifier');
  input.value = libelle;
  openModal('modal-modifier-parametre');
}

function openSupprimerParametre(button) {
  if (!button) return;
  var code = button.getAttribute('data-code');
  var id = button.getAttribute('data-id');
  var form = document.getElementById('form-supprimer-parametre');
  if (!code || !id || !form) return;

  form.setAttribute('action', '/parametres/' + encodeURIComponent(code) + '/' + encodeURIComponent(id) + '/supprimer');
  openModal('modal-supprimer-parametre');
}

// Ouvre la modale de confirmation de suppression et affiche le nom
function openSupprimerLot(nom) {
  var target = document.getElementById('supprimer-lot-nom');
  if (target) target.textContent = '« ' + nom + ' »';
  openModal('modal-supprimer-lot');
}

function openModifierLot() {
  openModal('modal-modifier-lot');
  window.setTimeout(function () {
    var input = document.getElementById('modifier-lot-nom');
    if (input) {
      input.focus();
      input.select();
    }
  }, 0);
}

document.addEventListener('input', function (event) {
  if (!event.target || event.target.id !== 'modifier-lot-initial') return;
  var current = document.getElementById('modifier-lot-actuel');
  if (!current) return;
  current.max = event.target.value || '';
  if (Number(current.value) > Number(event.target.value)) current.value = event.target.value;
});

function openModifierCategorie(id) {
  if (!id) return;
  fetch('/configuration-nourriture/' + id)
    .then(function (res) { if (!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function (data) {

      var form = document.getElementById('form-modifier-categorie');
      if (form) {
        form.setAttribute('action', '/configuration-nourriture/' + data.id + '/modifier');
      }

      var elNom = document.getElementById('modal-nom');
      if (elNom && data.nom) elNom.value = data.nom || '';

      openModal('modal-modifier-categorie');
    })
    .catch(function (err) {
      console.error('Erreur fetch categorie:', err);
      openModal('modal-modifier-categorie');
    });
}

function openModifierType(button) {
  var id = button && button.getAttribute ? button.getAttribute('data-id') : button;
  if (!id) return;

  fetch('/configuration-nourriture/type/' + id)
    .then(function (res) { if (!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function (data) {
      var form = document.getElementById('form-modifier-prix');
      if (form) {
        form.setAttribute('action', '/configuration-nourriture/type/' + data.id + '/modifier');
      }

      var elNom = document.getElementById('modifier-type-nom');
      if (elNom) elNom.value = data.nom || '';

      var elCategorie = document.getElementById('modifier-type-categorie');
      if (elCategorie) elCategorie.value = data.categorie && data.categorie.id ? data.categorie.id : '';

      var elUnite = document.getElementById('modifier-type-unite');
      if (elUnite) elUnite.value = data.unite && data.unite.id ? data.unite.id : '';

      var elPrix = document.getElementById('modifier-type-prix');
      if (elPrix) elPrix.value = data.prixActuel && data.prixActuel.prixkg != null ? data.prixActuel.prixkg : '';

      var elDate = document.getElementById('modifier-type-date');
      if (elDate && data.prixActuel && data.prixActuel.dateEffet) {
        var dateValue = data.prixActuel.dateEffet;
        if (typeof dateValue === 'string') {
          dateValue = dateValue.replace('Z', '').split('.')[0];
          if (dateValue.length > 16) {
            dateValue = dateValue.substring(0, 16);
          }
        }
        elDate.value = dateValue;
      } else if (elDate) {
        elDate.value = '';
      }

      var elLabel = document.getElementById('modifier-prix-nom');
      if (elLabel) elLabel.textContent = data.nom || '—';

      openModal('modal-modifier-prix');
    })
    .catch(function (err) {
      console.error('Erreur fetch type nourriture:', err);
    });
}

function openModifierVente(id) {
  var actualId = id && id.getAttribute ? id.getAttribute('data-id') : id;
  if (!actualId) return;

  fetch('/ventes/' + actualId)
    .then(function (res) { if (!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function (data) {

      var form = document.getElementById('form-modifier-vente');
      if (form) {
        // set form action to submit to the proper endpoint
        form.setAttribute('action', '/ventes/' + data.id + '/modifier');
      }

      var elLot = document.getElementById('modal-lot');
      if (elLot && data.lot && data.lot.id) elLot.value = data.lot.id;

      var elDate = document.getElementById('modal-date');
      if (elDate && data.date) {
        elDate.value = data.date;
      }

      var elQuantite = document.getElementById('modal-quantite');
      if (elQuantite) elQuantite.value = data.quantite || '';

      var elPoids = document.getElementById('modal-poids');
      if (elPoids && data.poids) elPoids.value = data.poids;

      var elPrix = document.getElementById('modal-prix');
      if (elPrix) elPrix.value = data.prix || '';

      var elAcheteur = document.getElementById('modal-acheteur');
      if (elAcheteur) elAcheteur.value = data.acheteur || '';

      openModal('modal-modifier-vente');
    })
    .catch(function (err) {
      console.error('Erreur fetch vente:', err);
      openModal('modal-modifier-vente');
    });
}

function openModifierMortalite(id) {
  var actualId = id && id.getAttribute ? id.getAttribute('data-id') : id;
  if (!actualId) return;

  fetch('/mortalite/' + actualId)
    .then(function (res) { if (!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function (data) {

      var form = document.getElementById('form-modifier-mortalite');
      if (form) {
        // set form action to submit to the proper endpoint
        form.setAttribute('action', '/mortalite/' + data.id + '/modifier');
      }

      var elLot = document.getElementById('modal-lot');
      if (elLot && data.lot && data.lot.id) elLot.value = data.lot.id;

      var elDate = document.getElementById('modal-date');
      if (elDate && data.date) {
        elDate.value = data.date;
      }

      var elNombre = document.getElementById('modal-nombre');
      if (elNombre) elNombre.value = data.nombre || '';

      var elCause = document.getElementById('modal-cause');
      if (elCause && data.cause && data.cause.id) elCause.value = data.cause.id;

      var elNotes = document.getElementById('modal-notes');
      if (elNotes) elNotes.value = data.notes || '';

      openModal('modal-modifier-mortalite');
    })
    .catch(function (err) {
      console.error('Erreur fetch mortalite:', err);
      openModal('modal-modifier-mortalite');
    });
}


function openModifierVaccin(id) {
  // fetch vaccinTraitement by id and prefill modal
  var actualId = id && id.getAttribute ? id.getAttribute('data-id') : id;
  if (!actualId) return;

  fetch('/vaccin-traitement/' + actualId)
    .then(function (res) { if (!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function (data) {
      // populate fields if present
      var form = document.getElementById('form-modifier-vaccin');
      if (form) {
        // set form action to submit to the proper endpoint
        form.setAttribute('action', '/vaccin-traitement/' + data.id + '/modifier');
      }

      var elLot = document.getElementById('modal-lot');
      if (elLot && data.lot && data.lot.id) elLot.value = data.lot.id;

      var elDate = document.getElementById('modal-date');
      if (elDate && data.date) {
        // server returns yyyy-MM-dd'T'HH:mm — set directly for datetime-local
        elDate.value = data.date;
      }

      var elType = document.getElementById('modal-type');
      if (elType && data.typeVaccintraitement && data.typeVaccintraitement.id) elType.value = data.typeVaccintraitement.id;

      var elProduit = document.getElementById('modal-produit');
      if (elProduit) elProduit.value = data.produit || '';

      var elCout = document.getElementById('modal-cout');
      if (elCout) elCout.value = data.cout != null ? data.cout : '';

      var elStatut = document.getElementById('modal-statut');
      if (elStatut && data.statut && data.statut.id) elStatut.value = data.statut.id;

      var elNotes = document.getElementById('modal-notes');
      if (elNotes) elNotes.value = data.notes || '';

      openModal('modal-modifier-vaccin');
    })
    .catch(function (err) {
      console.error('Erreur fetch vaccin:', err);
      openModal('modal-modifier-vaccin');
    });
}

function openModifierMouvement(id) {
  if (!id) return;
  fetch('/stock-nourriture/mouvement/' + id)
    .then(function (res) { if (!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function (data) {
      var form = document.getElementById('form-modifier-mouvement');
      if (form) {
        form.setAttribute('action', '/stock-nourriture/' + data.id + '/modifier');
      }

      var elType = document.getElementById('edit-type-nourriture');
      if (elType) elType.value = data.typeNourritureId || '';
      var elTypeMvt = document.getElementById('edit-type-mouvement');
      if (elTypeMvt) elTypeMvt.value = data.typeMouvementStockId || '';
      var elQuant = document.getElementById('edit-quantite');
      if (elQuant) elQuant.value = data.quantite != null ? data.quantite : '';
      var elPrix = document.getElementById('edit-prix');
      if (elPrix) elPrix.value = data.prixAchat != null ? data.prixAchat : '';

      var elDate = document.getElementById('edit-date');
      if (elDate) {
        var dateValue = data.date || '';
        if (dateValue) {
          dateValue = dateValue.replace('Z', '');
          dateValue = dateValue.split('.')[0];
          if (dateValue.length > 16) dateValue = dateValue.substring(0, 16);
        }
        elDate.value = dateValue;
      }

      openModal('modal-modifier-mouvement');
    })
    .catch(function (err) {
      console.error('Erreur fetch mouvement:', err);
      openModal('modal-modifier-mouvement');
    });
}

function openDeleteConfirmation(config) {
  if (!config || !config.id) return;

  var form = document.getElementById(config.formId);
  if (form) {
    form.setAttribute('action', config.actionBase + config.id + '/supprimer');
  }

  var label = document.getElementById(config.labelId);
  if (label) {
    label.textContent = config.labelText || '—';
  }

  openModal(config.modalId);
}

function openDeleteMortalite(button) {
  if (!button || !button.getAttribute) return;
  openDeleteConfirmation({
    id: button.getAttribute('data-id'),
    actionBase: '/mortalite/',
    modalId: 'modal-supprimer-mortalite',
    formId: 'form-supprimer-mortalite',
    labelId: 'supprimer-mortalite-nom',
    labelText: '« ' + (button.getAttribute('data-date') || '—') + ' · ' + (button.getAttribute('data-lot') || '—') + ' · ' + (button.getAttribute('data-cause') || '—') + ' »'
  });
}

function openDeleteVaccin(button) {
  if (!button || !button.getAttribute) return;
  openDeleteConfirmation({
    id: button.getAttribute('data-id'),
    actionBase: '/vaccin-traitement/',
    modalId: 'modal-supprimer-vaccin',
    formId: 'form-supprimer-vaccin',
    labelId: 'supprimer-vaccin-nom',
    labelText: '« ' + (button.getAttribute('data-date') || '—') + ' · ' + (button.getAttribute('data-lot') || '—') + ' · ' + (button.getAttribute('data-type') || '—') + ' »'
  });
}

function openDeleteVente(button) {
  if (!button || !button.getAttribute) return;
  openDeleteConfirmation({
    id: button.getAttribute('data-id'),
    actionBase: '/ventes/',
    modalId: 'modal-supprimer-vente',
    formId: 'form-supprimer-vente',
    labelId: 'supprimer-vente-nom',
    labelText: '« ' + (button.getAttribute('data-date') || '—') + ' · ' + (button.getAttribute('data-lot') || '—') + ' · ' + (button.getAttribute('data-quantite') || '—') + ' »'
  });
}

function openDeleteConsommation(button) {
  if (!button || !button.getAttribute) return;

  var id = button.getAttribute('data-id');
  if (!id) return;

  var label = document.getElementById('supprimer-consommation-label');
  if (label) {
    var date = button.getAttribute('data-date') || '—';
    var lot = button.getAttribute('data-lot') || '—';
    var type = button.getAttribute('data-type') || '—';
    var quantite = button.getAttribute('data-quantite') || '—';
    label.textContent = '« ' + date + ' · ' + lot + ' · ' + type + ' · ' + quantite + ' »';
  }

  var form = document.getElementById('form-supprimer-consommation');
  if (form) {
    form.setAttribute('action', '/consommation-journaliere/' + id + '/supprimer');
  }

  openModal('modal-supprimer-consommation');
}

function openModifierConsommation(row) {
  if (!row || !row.getAttribute) return;

  var id = row.getAttribute('data-id');
  if (!id) return;

  var form = document.getElementById('form-modifier-consommation');
  if (form) {
    form.setAttribute('action', '/consommation-journaliere/' + id + '/modifier');
  }

  var elLot = document.getElementById('edit-consommation-lot');
  if (elLot) elLot.value = row.getAttribute('data-lot-id') || '';

  var elDate = document.getElementById('edit-consommation-date');
  if (elDate) elDate.value = row.getAttribute('data-date') || '';

  var elType = document.getElementById('edit-consommation-type');
  if (elType) elType.value = row.getAttribute('data-type-id') || '';

  var elQuantite = document.getElementById('edit-consommation-quantite');
  if (elQuantite) elQuantite.value = row.getAttribute('data-quantite') || '';

  openModal('modal-modifier-consommation');
}

document.addEventListener('click', function (e) {
  var openTrigger = e.target.closest && e.target.closest('[data-open-modal]');
  if (openTrigger) {
    var modalId = openTrigger.getAttribute('data-open-modal');
    // if opening the edit-mouvement modal, prefill the form from data attributes
    if (modalId === 'modal-modifier-mouvement') {
      try {
        var btn = openTrigger;
        var form = document.getElementById('form-modifier-mouvement');
        if (form && btn) {
          var id = btn.getAttribute('data-id');
          var quantite = btn.getAttribute('data-quantite');
          var date = btn.getAttribute('data-date');
          var type = btn.getAttribute('data-type');
          var typemvt = btn.getAttribute('data-typemvt');
          var prix = btn.getAttribute('data-prix');

          form.setAttribute('action', '/stock-nourriture/' + id + '/modifier');

          var elType = document.getElementById('edit-type-nourriture');
          if (elType) elType.value = type || '';
          var elTypeMvt = document.getElementById('edit-type-mouvement');
          if (elTypeMvt) elTypeMvt.value = typemvt || '';
          var elQuant = document.getElementById('edit-quantite');
          if (elQuant) elQuant.value = quantite || '';
          var elDate = document.getElementById('edit-date');
          if (elDate) elDate.value = date || '';
          var elPrix = document.getElementById('edit-prix');
          if (elPrix) elPrix.value = prix || '';
        }
      } catch (err) {
        console.error('Erreur préremplissage modale mouvement:', err);
      }
    }
    if (modalId) openModal(modalId);
    return;
  }

  var deleteConsTrigger = e.target.closest && e.target.closest('[data-open-delete-consommation]');
  if (deleteConsTrigger) {
    openDeleteConsommation(deleteConsTrigger);
    return;
  }

  var deleteMortaliteTrigger = e.target.closest && e.target.closest('[data-open-delete-mortalite]');
  if (deleteMortaliteTrigger) {
    openDeleteMortalite(deleteMortaliteTrigger);
    return;
  }

  var deleteVaccinTrigger = e.target.closest && e.target.closest('[data-open-delete-vaccin]');
  if (deleteVaccinTrigger) {
    openDeleteVaccin(deleteVaccinTrigger);
    return;
  }

  var deleteVenteTrigger = e.target.closest && e.target.closest('[data-open-delete-vente]');
  if (deleteVenteTrigger) {
    openDeleteVente(deleteVenteTrigger);
    return;
  }

  var consommationTrigger = e.target.closest && e.target.closest('[data-open-modifier-consommation]');
  if (consommationTrigger) {
    openModifierConsommation(consommationTrigger);
    return;
  }

  var closeTrigger = e.target.closest && e.target.closest('[data-close-modal]');
  if (closeTrigger) {
    var closeModalId = closeTrigger.getAttribute('data-close-modal');
    if (closeModalId) closeModal(closeModalId);
    return;
  }

  var categorieTrigger = e.target.closest && e.target.closest('[data-open-modifier-categorie]');
  if (categorieTrigger) {
    var categorieId = categorieTrigger.getAttribute('data-id');
    if (categorieId) openModifierCategorie(categorieId);
    return;
  }

  var typeTrigger = e.target.closest && e.target.closest('[data-open-modifier-type]');
  if (typeTrigger) {
    openModifierType(typeTrigger);
    return;
  }

  var deleteTrigger = e.target.closest && e.target.closest('[data-open-delete-type]');
  if (deleteTrigger) {
    var deleteId = deleteTrigger.getAttribute('data-id');
    var deleteName = deleteTrigger.getAttribute('data-name') || 'ce type de nourriture';
    var deleteForm = document.getElementById('form-supprimer-type');
    var deleteLabel = document.getElementById('supprimer-type-nom');

    if (deleteForm && deleteId) {
      deleteForm.setAttribute('action', '/configuration-nourriture/type/' + deleteId + '/supprimer');
    }
    if (deleteLabel) {
      deleteLabel.textContent = '« ' + deleteName + ' »';
    }

    openModal('modal-supprimer-type');
    return;
  }

  var deleteMouvementTrigger = e.target.closest && e.target.closest('[data-open-delete-mouvement]');
  if (deleteMouvementTrigger) {
    var deleteId = deleteMouvementTrigger.getAttribute('data-id');
    var deleteName = deleteMouvementTrigger.getAttribute('data-name') || 'ce mouvement';
    var deleteForm = document.getElementById('form-supprimer-type');
    var deleteLabel = document.getElementById('supprimer-type-nom');

    if (deleteForm && deleteId) {
      deleteForm.setAttribute('action', '/stock-nourriture/mouvement/' + deleteId + '/supprimer');
    }
    if (deleteLabel) {
      deleteLabel.textContent = '« ' + deleteName + ' »';
    }

    openModal('modal-supprimer-type');
    return;
  }

  if (e.target.classList && e.target.classList.contains('modal-overlay')) {
    closeModal(e.target.id);
  }
});

document.addEventListener('keydown', function (e) {
  if (e.key === 'Escape') {
    document.querySelectorAll('.modal-overlay.open').forEach(function (el) {
      closeModal(el.id);
    });
  }
});

// Rentabilité — simulation de seuil de rentabilité
function formatNumberFr(n) {
  try {
    return new Intl.NumberFormat('fr-FR').format(Math.round(n));
  } catch (e) {
    return n;
  }
}

function updateSimulation() {
  var priceEl = document.getElementById('sim-price');
  var qtyEl = document.getElementById('sim-qty');
  var investEl = document.getElementById('sim-total-investment');
  var revEl = document.getElementById('sim-revenue');
  var invDisplay = document.getElementById('sim-investment');
  var marginEl = document.getElementById('sim-margin');

  if (!priceEl || !qtyEl || !investEl || !revEl || !marginEl) return;

  var price = parseFloat(priceEl.value);
  var qty = parseFloat(qtyEl.value);
  var invest = parseFloat(investEl.value);

  if (isNaN(price) || isNaN(qty) || price <= 0 || qty <= 0) {
    revEl.textContent = '— Ar';
    marginEl.textContent = '— Ar';
    return;
  }

  var revenue = price * qty;
  var margin = revenue - (isNaN(invest) ? 0 : invest);

  revEl.textContent = formatNumberFr(revenue) + ' Ar';
  var marginText = (margin >= 0 ? formatNumberFr(margin) : '-' + formatNumberFr(Math.abs(margin))) + ' Ar';
  marginEl.textContent = marginText;
  // color class: negative -> red, else green
  if (margin < 0) {
    marginEl.classList.add('sim-negative');
    marginEl.classList.remove('sim-positive');
  } else {
    marginEl.classList.add('sim-positive');
    marginEl.classList.remove('sim-negative');
  }
  // investment display stays server-formatted in sim-investment element
}

document.addEventListener('input', function (e) {
  if (e.target && (e.target.id === 'sim-price' || e.target.id === 'sim-qty')) {
    updateSimulation();
  }
});

// initialize on load
document.addEventListener('DOMContentLoaded', function () {
  updateSimulation();
});

// Démo : empêche l'envoi réel des formulaires (pas de backend) et referme la modale
// document.addEventListener('submit', function(e){
//   var overlay = e.target.closest && e.target.closest('.modal-overlay');
//   if(overlay){
//     e.preventDefault();
//     closeModal(overlay.id);
//   }
// });
