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

// Ouvre la modale de confirmation de suppression et affiche le nom
function openSupprimerLot(nom) {
  var target = document.getElementById('supprimer-lot-nom');
  if (target) target.textContent = '« ' + nom + ' »';
  openModal('modal-supprimer-lot');
}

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
      console.error('Erreur fetch vente:', err);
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
  if (!id) return;
  fetch('/ventes/' + id)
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
  if (!id) return;
  fetch('/mortalite/' + id)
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
  if (!id) return;
  fetch('/vaccin-traitement/' + id)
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

document.addEventListener('click', function (e) {
  var openTrigger = e.target.closest && e.target.closest('[data-open-modal]');
  if (openTrigger) {
    var modalId = openTrigger.getAttribute('data-open-modal');
    if (modalId) openModal(modalId);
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

// Démo : empêche l'envoi réel des formulaires (pas de backend) et referme la modale
// document.addEventListener('submit', function(e){
//   var overlay = e.target.closest && e.target.closest('.modal-overlay');
//   if(overlay){
//     e.preventDefault();
//     closeModal(overlay.id);
//   }
// });
