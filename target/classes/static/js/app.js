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
