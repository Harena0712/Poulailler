// Poulailler — comportement partagé des modales (aucun backend : pure démo d'interface)

function openModal(id){
  var el = document.getElementById(id);
  if(!el) return;
  el.classList.add('open');
  document.body.style.overflow = 'hidden';
}

function closeModal(id){
  var el = document.getElementById(id);
  if(!el) return;
  el.classList.remove('open');
  document.body.style.overflow = '';
}

// Ouvre la modale de confirmation de suppression et affiche le nom
function openSupprimerLot(nom){
  var target = document.getElementById('supprimer-lot-nom');
  if(target) target.textContent = '« ' + nom + ' »';
  openModal('modal-supprimer-lot');
}

function openModifierMortalite(id){
  if(!id) return;
  fetch('/mortalite/' + id)
    .then(function(res){ if(!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function(data){

      var form = document.getElementById('form-modifier-mortalite');
      if(form) {
        // set form action to submit to the proper endpoint
        form.setAttribute('action', '/mortalite/' + data.id + '/modifier');
      }

      var elLot = document.getElementById('modal-lot');
      if(elLot && data.lot && data.lot.id) elLot.value = data.lot.id;

      var elDate = document.getElementById('modal-date');
      if(elDate && data.date){
        elDate.value = data.date;
      }

      var elNombre = document.getElementById('modal-nombre');
      if(elNombre) elNombre.value = data.nombre || '';

      var elCause = document.getElementById('modal-cause');
      if(elCause && data.cause && data.cause.id) elCause.value = data.cause.id;

      var elNotes = document.getElementById('modal-notes');
      if(elNotes) elNotes.value = data.notes || '';

      openModal('modal-modifier-mortalite');
    })
    .catch(function(err){
      console.error('Erreur fetch mortalite:', err);
      openModal('modal-modifier-mortalite');
    });
}


function openModifierVaccin(id){
  // fetch vaccinTraitement by id and prefill modal
  if(!id) return;
  fetch('/vaccin-traitement/' + id)
    .then(function(res){ if(!res.ok) throw new Error('Network error'); return res.json(); })
    .then(function(data){
      // populate fields if present
      var form = document.getElementById('form-modifier-vaccin');
      if(form) {
        // set form action to submit to the proper endpoint
        form.setAttribute('action', '/vaccin-traitement/' + data.id + '/modifier');
      }

      var elLot = document.getElementById('modal-lot');
      if(elLot && data.lot && data.lot.id) elLot.value = data.lot.id;

      var elDate = document.getElementById('modal-date');
      if(elDate && data.date){
        // server returns yyyy-MM-dd'T'HH:mm — set directly for datetime-local
        elDate.value = data.date;
      }

      var elType = document.getElementById('modal-type');
      if(elType && data.typeVaccintraitement && data.typeVaccintraitement.id) elType.value = data.typeVaccintraitement.id;

      var elProduit = document.getElementById('modal-produit');
      if(elProduit) elProduit.value = data.produit || '';

      var elCout = document.getElementById('modal-cout');
      if(elCout) elCout.value = data.cout != null ? data.cout : '';

      var elStatut = document.getElementById('modal-statut');
      if(elStatut && data.statut && data.statut.id) elStatut.value = data.statut.id;

      var elNotes = document.getElementById('modal-notes');
      if(elNotes) elNotes.value = data.notes || '';

      openModal('modal-modifier-vaccin');
    })
    .catch(function(err){
      console.error('Erreur fetch vaccin:', err);
      openModal('modal-modifier-vaccin');
    });
}

document.addEventListener('click', function(e){
  if(e.target.classList && e.target.classList.contains('modal-overlay')){
    closeModal(e.target.id);
  }
});

document.addEventListener('keydown', function(e){
  if(e.key === 'Escape'){
    document.querySelectorAll('.modal-overlay.open').forEach(function(el){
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
