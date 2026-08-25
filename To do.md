# TODO — Poulailler

## 1. Page "Poussins / Lots"

### 1.1 Modèle — `Lot`, `StatutLot`

- [x] Model `Lot` (id, nom, dateDebut, effectifInitial, effectifActuel, idStatut `@ONETOMANY`, prixAchat, fournisseur, notes, createdAt, updatedAt)
- [x] Model `StatutLot` (id, libelle)

---

### 1.2 Repository — `LotRepository`, `StatutLotRepository`

- [x] LotRepository
  - [x] `LotRepository extends JpaRepository<Lot, Integer>`

- [x] StatutLotRepository
  - [x] `StatutLotRepository extends JpaRepository<StatutLot, Integer>`

---

### 1.3 Service

- [x] LotService
  - [x] `Void save(Lot lot)` — inserer un lot dans la base de donnée
  - [x] `List<Lot> getAll()` — récupère toutes les lots
  - [x] `Lot getById(int id)` — récupère un lot
  - [x] `Void delete(Lot lot)` — supprimer un lot
  - [x] `double tauxSurvieLot(int id)` — supprimer un lot
  - [x] `long ageLot(int id)` — supprimer un lot

- [x] StatutLotService
  - [x] `List<StatutLot> getAll()` — récupère toutes les statutLots

---

### 1.4 Controller — `LotController`

- [x] `GET /lots`
  - Prend la liste des `lots` 
  - Afficher dans `lot/liste.html`

- [x] `POST /lots/ajouter`
  - Prend le `lot` a ajouter et l'insert dans la base
  - Reste dans `lot/liste.html`, la formulaire d'ajout est afficher par js

- [x] `GET /lots/id`
  - Prend le `lot` par son id
  - Afficher dans `lot/detail.html`

- [ ] `POST /lots/id/modifier`
  - Prend le `lot` modifier et l'insert dans la base
  - Reste dans `lot/detail.html`, la formulaire de modification est afficher par js

- [x] `POST /lots/id/supprimer`
  - Supprime le `lot` par son id
  - Revenir dans `lot/liste.html`

--- 

### 1.5 Page Thymeleaf

- [x] Création des pages pour les lots dans:
  - [x] `lot/liste.html`
  - [x] `lot/detail.html`

---

## 2. Page "Suivi journalier"

### 2.1 Modèle — `ConsommationJournaliere`, `MouvementStock`, `StockNourriture`, `TypeMouvementStock`, `TypeNourriture`, `CategorieNourriture`, `StadeNourriture`, `ResumeConsommationDTO`, `PrixNourriture`

- [x] Model `ConsommationJournaliere` (id, idLot, date, idTypeNourriture, quantite)
- [x] Model `MouvementStock` (id, idTypeNourriture, date, quantite, idTypeMouvementStock)
- [x] Model `StockNourriture` (id, idTypeNourriture, quantiteActuelle)
- [x] Model `TypeMouvementStock` (id, libelle)
- [x] Model `TypeNourriture` (id, nom, idCategorie, idStade)
- [x] Model `CategorieNourriture` (id, nom, utiliseStades)
- [x] Model `StadeNourriture` (id, idCategorie, nom)
- [x] Model `ResumeConsommationDTO` (Lot, List<StockNourriture>, prix)
- [x] Model `PrixNourriture` (id, idCategorie, nom)

---

### 2.2 Repository — `ConsommationJournaliereRepository`, `MouvementStockRepository`, `StockNourritureRepository`, `TypeMouvementStockRepository`, `TypeNourritureRepository`, `CategorieNourritureRepository`, `StadeNourritureRepository`, `PrixNourritureRepository`

- [x] ConsommationJournaliereRepository
  - [x] `ConsommationJournaliereRepository extends JpaRepository<ConsommationJournaliere, Integer>`

- [x] MouvementStockRepository
  - [x] `MouvementStockRepository extends JpaRepository<MouvementStock, Integer>`

- [x] StockNourritureRepository
  - [x] `StockNourritureRepository extends JpaRepository<StockNourriture, Integer>`

- [x] TypeMouvementStockRepository
  - [x] `TypeMouvementStockRepository extends JpaRepository<TypeMouvementStock, Integer>`

- [x] TypeNourritureRepository
  - [x] `TypeNourritureRepository extends JpaRepository<TypeNourriture, Integer>`

- [x] CategorieNourritureRepository
  - [x] `CategorieNourritureRepository extends JpaRepository<CategorieNourriture, Integer>`

- [x] StadeNourritureRepository
  - [x] `StadeNourritureRepository extends JpaRepository<StadeNourriture, Integer>`

- [x] PrixNourritureRepository
  - [x] `PrixNourritureRepository extends JpaRepository<PrixNourriture, Integer>`

---

### 2.3 Service — `ConsommationJournaliereService`, `MouvementStockService`, `StockNourritureService`, `TypeMouvementStockService`, `TypeNourritureService`, `PrixNourritureService`

- [x] ConsommationJournaliereService
  - [x] `Void save(ConsommationJournaliere consommationJournaliere)` — inserer un consommation journaliere  dans la base de donnée
  - [x] `List<ConsommationJournaliere> getAll()` — récupère toutes les consommations journalieres
  - [x] `ConsommationJournaliere getById(int id)` — récupère un consommation journaliere 
  - [x] `Void delete(int id)` — supprimer un consommationJournaliere
  - [x] `List<ConsommationJournaliere> resumeParLot()` — récupère toutes les resumées de consommations journalieres par lot

- [x] MouvementStockService
  - [x] `Void save(MouvementStock mouvementStock)` — inserer un mouvementStock  dans la base de donnée
  - [x] `List<MouvementStock> getAll()` — récupère toutes les mouvementStocks
  - [x] `MouvementStock getById(int id)` — récupère un mouvementStock 
  - [x] `Void delete(int id)` — supprimer un mouvementStock

- [x] PrixNourritureService
  - [x] `Void save(PrixNourriture PrixNourriture)` — inserer un PrixNourriture  dans la base de donnée
  - [x] `List<PrixNourriture> getAll()` — récupère toutes les PrixNourritures
  - [x] `PrixNourriture getById(int id)` — récupère un PrixNourriture 
  - [x] `Void delete(int id)` — supprimer un PrixNourriture

- [x] StockNourritureService
  - [x] `Void save(StockNourriture StockNourriture)` — inserer un StockNourriture  dans la base de donnée
  - [x] `Void delete(StockNourriture StockNourriture)` — supprimer un StockNourriture  dans la base de donnée

- [x] TypeMouvementStockService
  - [x] `List<TypeMouvement> getAll()` — récupère toutes les typeMouvement

- [x] TypeNourritureService
  - [x] `List<TypeNourriture> getAll()` — récupère toutes les typeNourriture

---

### 2.4 Controller — `ConsommationJournaliereController`

- [x] `GET /consommation-journaliere`
  - Prend la liste des `consommationJournalieres`: [heure, lot, type de nourriture, quantité] que ceux d'aujourd'hui
  - Fait un liste de resumé par `consommationJournalieres`: [lot, qnt type de nourriture 1,  qnt type de nourriture 2,  qnt type de nourriture n, cout (a calculer)]  
  - Afficher dans `consommationJournalieres/liste.html`

- [x] `POST /consommation-journaliere/id/ajouter`
  - Prend le `consommationJournalieres` a ajouter et l'insert dans la base
  - Créer un `MouvementStock` a ajouter et l'insert dans la base
  - Mettre a jour le `StockNourriture` 
  - Reste dans `consommationJournalieres/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /consommation-journaliere/id`
  - Prend le `consommationJournalieres` par son id
  - Affiche l'argent depenser par poussin, le totl des prix depenser (sakafo) du lot, et le nombre de poussins restant du lot
  - Afficher dans `consommationJournalieres/detail.html` avec filtre (date)

- [ ] `POST /consommation-journaliere/id/modifier`
  - Prend le `consommationJournalieres` modifier et l'insert dans la base
  - Créer un `MouvementStock` a ajouter et l'insert dans la base
  - Mettre a jour le `StockNourriture` : calculer via typeMouvementStock
  - Reste dans `consommationJournalieres/detail.html`, la formulaire de modification est afficher par js

- [ ] `GET /consommation-journaliere/id/supprimer`
  - Supprime le `consommationJournalieres` par son id
  - Revenir dans `consommationJournalieres/liste.html`

---

### 2.5 Page Thymeleaf

- [ ] Création des pages pour les consommationJournalieress dans:
  - [x] `consommationJournalieres/liste.html`
  - [ ] `consommationJournalieres/detail.html`


---

## 3. Page "Vaccins & traitements"

### 3.1 Modèle — `VaccinTraitement`, `TypeVaccintraitement`, `StatutVaccinTraitement`

- [x] Model `VaccinTraitement` (id, idLot, date, idTypeVaccinTraitement, produit, cout, idStatut, notes)
- [x] Model `TypeVaccintraitement` (id, libelle)
- [x] Model `StatutVaccinTraitement` (id, libelle)

---

### 3.2 Repository — `VaccinTraitementRepository`, `TypeVaccintraitementRepository`, `StatutVaccinTraitementRepository`

- [x] VaccinTraitementRepository
  - [x] `VaccinTraitementRepository extends JpaRepository<VaccinTraitement, Integer>`

- [x] TypeVaccintraitementRepository
  - [x] `TypeVaccintraitementRepository extends JpaRepository<TypeVaccintraitement, Integer>`

- [x] StatutVaccinTraitementRepository
  - [x] `StatutVaccinTraitementRepository extends JpaRepository<StatutVaccinTraitement, Integer>`

---

### 3.3 Service — `VaccinTraitementService`, `TypeVaccintraitementService`, `StatutVaccinTraitementService`

- [x] VaccinTraitementService
  - [x] `Void save(VaccinTraitement vaccinTraitement)` — inserer un consommation journaliere  dans la base de donnée
  - [x] `List<VaccinTraitement> getAll()` — récupère toutes les consommations journalieres
  - [x] `VaccinTraitement getById(int id)` — récupère un consommation journaliere 
  - [x] `Void delete(int id)` — supprimer un VaccinTraitement

- [x] TypeVaccintraitementService
  - [x] `List<TypeVaccinTraitement> getAll()` — récupère toutes les consommations journalieres

- [x] StatutVaccinTraitementService
  - [x] `List<StatutVaccinTraitement> getAll()` — récupère toutes les consommations journalieres

---

### 3.4 Controller — `VaccinTraitementController`

- [ ] `GET /vaccin-traitement`
  - Prend la liste des `VaccinTraitement`: [date, lot, type, statut, cout]
  - Prend la liste des `TypeVaccinTraitement`, a utiliser dans le formulaire
  - Prend la liste des `StatutVaccinTraitement`, a utiliser dans le formulaire
  - Prend la liste des `lot`, a utiliser dans le formulaire
  - Afficher dans `vaccinTraitement/liste.html`

- [x] `POST /vaccinTraitement/ajouter`
  - Prend le `vaccinTraitement` a ajouter et l'insert dans la base
  - Reste dans `vaccinTraitement/liste.html`, la formulaire de modification est afficher par js
  - 
- [x] `POST /vaccin-traitement/id/modifier`
  - Prend le `vaccinTraitement` modifier et l'insert dans la base
  - Reste dans `vaccinTraitement/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /vaccin-traitement/id/supprimer`
  - Supprime le `vaccinTraitement` par son id
  - Revenir dans `vaccinTraitement/liste.html`

---

### 3.5 Page Thymeleaf

- [x] Création des pages pour les vaccinTraitement dans:
  - [x] `vaccinTraitement/liste.html`


---

## 4. Page "Mortalité"

### 4.1 Modèle — `Mortalite`, `CauseMortalite`

- [x] Model `Mortalite` (id, idLot, date, nombre, cause, notes)
- [x] Model `CauseMortalite` (id, libelle)

---

### 4.2 Repository — `MortaliteRepository`, `CauseMortaliteRepository`

- [x] MortaliteRepository
  - [x] `MortaliteRepository extends JpaRepository<Mortalite, Integer>`

- [x] CauseMortaliteRepository
  - [x] `CauseMortaliteRepository extends JpaRepository<CauseMortalite, Integer>`

---

### 4.3 Service — `MortaliteService`, `CauseMortaliteService`

- [ ] MortaliteService
  - [x] `Void save(Mortalite mortalite)` — inserer un mortalite dans la base de donnée
  - [x] `List<Mortalite> getAll()` — récupère toutes les mortalites
  - [x] `Mortalite getById(int id)` — récupère un mortalite 
  - [x] `Void delete(int id)` — supprimer un mortalite
  - [x] `int totalNbMort()` — somme des poussins mort de tout les lots
  - [x] `double tatuxMortalité()` —  taux de mortalité des poussins

- [x] LotService
  - [x] `int totalNbInitial()` — somme des poussins mort de tout les lots
  - [x] `int nbPoussinReste()` — nombre des poussins restant de tout les lots

- [x] CauseMortaliteservice
  - [x] `List<CauseMortalite> getAll()` — récupère toutes les causeMortalites

---

### 4.4 Controller — `MortaliteController`

- [x] `GET /mortalite`
  - Prend la liste des `mortalite`: [date, lot, nombre, cause]
  - Prend la liste des `lot`, a utiliser dans le formulaire
  - Prend la liste des `mortalite`, a utiliser dans le formulaire
  - Prend le `nombre total des mort`, a afficher 
  - Prend le `taux de mortalité`, a afficher 
  - Prend le `nombre total des poussins restant`, a afficher 
  - Afficher dans `mortalite/liste.html`

- [x] `POST /ajouter`
  - Prend le `mortalite` a ajouter et l'insert dans la base
  - Reste dans `mortalite/liste.html`, la formulaire de modification est afficher par js

- [x] `POST /mortalite/id/modifier`
  - Prend le `mortalite` a modifier puis le modifier et l'insert dans la base
  - Reste dans `mortalite/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /mortalite/id/supprimer`
  - Supprime le `mortalite` par son id
  - Revenir dans `mortalite/liste.html`

---

### 4.5 Page Thymeleaf

- [x] Création des pages pour les lots dans:
  - [x] `mortalite/liste.html`


---

## 5. Page "Ventes"

### 5.1 Modèle — `Vente`

- [x] Model `Vente` (id, idLot, date, quantiteVendue, poidsTotal, prixTotal, acheteur)

---

### 5.2 Repository — `VenteRepository`

- [x] VenteRepository
  - [x] `VenteRepository extends JpaRepository<Vente, Integer>`

---

### 5.3 Service — `VenteService`

- [ ] VenteService
  - [x] `Void save(Vente vente)` — inserer un vente dans la base de donnée
  - [x] `List<Vente> getAll()` — récupère toutes les ventes
  - [x] `Vente getById(int id)` — récupère un vente 
  - [x] `Void delete(int id)` — supprimer un vente
  - [x] `int totalVendue()` — somme des poussins vendues de tout les lots
  - [x] `double totalRevenu()` —  Somme des revenues total
  - [ ] `double prixVenteMoyenne()` —  prix de vente moyenne

- [x] LotService
  - [x] `int nbPoussinReste()` — nombre des poussins restant de tout les lots (pour afficher [nbVendue / nbRestant])

---

### 5.4 Controller — `VenteController`

- [x] `GET /vente`
  - Prend la liste des `vente`: [date, lot, nombre, prix]
  - Prend la liste des `lot`, a utiliser dans le formulaire
  - Prend le `nombre total des poussins vendues`, a afficher 
  - Prend le `revenue total`, a afficher 
  - Prend le `prix de vente moyenne`, a afficher 
  - Afficher dans `vente/liste.html`

- [x] `POST /vente/ajouter`
  - Prend le `vente` a ajouter et l'insert dans la base
  - Reste dans `vente/liste.html`, la formulaire de modification est afficher par js

- [x] `POST /vente/id/modifier`
  - Prend le `vente` a modifier puis le modifier et l'insert dans la base
  - Reste dans `vente/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /vente/id/supprimer`
  - Supprime le `vente` par son id
  - Revenir dans `vente/liste.html`

---

### 5.5 Page Thymeleaf

- [x] Création de(s) page(s) pour le(s) vente(s) dans:
  - [x] `vente/liste.html`


---

## 6. Page "Catégories de nourriture"

### 6.1 Modèle — `CategorieNourriture (existe deja)`, `StadeNourriture (existe deja)`

---

### 6.2 Repository — `CategorieNourritureRepository (existe deja)`, `StadeNourritureRepository (existe deja)`

---

### 6.3 Service — `CategorieNourritureService`, `StadeNourritureService`

- [x] CategorieNourritureService
  - [x] `Void save(CategorieNourriture categorieNourriture)` — inserer un CategorieNourriture dans la base de donnée
  - [x] `List<CategorieNourriture> getAll()` — récupère toutes les CategorieNourritures
  - [x] `CategorieNourriture getById(int id)` — récupère un CategorieNourriture 
  - [x] `Void delete(int id)` — supprimer un CategorieNourriture

- [x] StadeNourritureService
  - [x] `Void save(StadeNourriture stadeNourriture)` — inserer un StadeNourriture dans la base de donnée
  - [x] `List<StadeNourriture> getAll()` — récupère toutes les StadeNourritures
  - [x] `StadeNourriture getById(int id)` — récupère un StadeNourriture 
  - [x] `Void delete(int id)` — supprimer un StadeNourriture (bouton iconne quand hover pour supprimer)

---

### 6.4 Controller — `CategorieNourritureController`

- [ ] `GET /categorie-nourriture`
  - Prend la liste des `categorieNourriture`
  - Prend la liste des `stadeNourriture`
  - Afficher dans `categorieNourriture/liste.html`

- [ ] `POST /categorie-nourriture/id/ajouter`
  - Prend le `categorieNourriture` a ajouter et l'insert dans la base
  - Reste dans `categorieNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `POST /categorie-nourriture/id/ajouter-stade`
  - Prend le `categorieNourriture` a ajouter et l'insert dans la base
  - Reste dans `categorieNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `POST /categorie-nourriture/id/modifier`
  - Prend le `categorieNourriture` a modifier puis le modifier et l'insert dans la base
  - Prend le `stadeNourriture` a modifier puis le modifier et l'insert dans la base
  - Reste dans `categorieNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /categorie-nourriture/id/supprimer`
  - Supprime le `stadeNourriture` qui ont idCategorie = id du categorie nourriture a supprimer
  - Supprime le `categorieNourriture` par son id
  - Revenir dans `categorieNourriture/liste.html`

---

### 6.5 Page Thymeleaf

- [ ] Création de(s) page(s) pour le(s) vente(s) dans:
  - [ ] `categorieNourriture/liste.html`


---

## 7. Page "Configuration nourriture"

### 7.1 Modèle — `TypeNourriture (existe deja)`, `PrixNourriture`, `VariationPrixDTO`

- [ ] Model `PrixNourriture` (id, idCategorie, nom)
- [ ] Model `VariationPrixDTO` (id, idTypeNourriture, prix, variation)

---

### 7.2 Repository — `TypeNourritureRepository  (existe deja)`, `PrixNourritureRepository`

- [ ] PrixNourritureRepository
  - [ ] `PrixNourritureRepository extends JpaRepository<PrixNourriture, Integer>`

---

### 7.3 Service — `TypeNourritureService`, `PrixNourritureService`

- [ ] TypeNourritureService
  - [ ] `void save()` — insert le nouveau type nourriture
  - [ ] `TypeNourriture getById(int id)` — prend le type nourriture par son id
  - [ ] `void delete(int id)` — supprille le type nourriture par son id

- [ ] PrixNourritureService
  - [ ] `Void save(PrixNourriture PrixNourriture)` — inserer un PrixNourriture dans la base de donnée
  - [ ] `List<PrixNourriture> getAll()` — récupère toutes les PrixNourritures
  - [ ] `PrixNourriture getById(int id)` — récupère un PrixNourriture 
  - [ ] `void delete(int id)` — supprimer un PrixNourriture (bouton iconne quand hover pour supprimer)
  - [ ] `List<VariationPrixDTO> variationPrixTypeNourriture()` — liste des variation des prix de chaque ttype de nourriture

---

### 7.4 Controller — `ConfigurationNourritureController`

- [ ] `GET /configuration-nourriture`
  - Prend la liste des `typeNourriture`
  - Prend la liste des `prixNourriture`
  - Prend la liste des `variationPrixTypeNourriture`
  - Afficher dans `configurationNourriture/liste.html`

- [ ] `POST /configuration-nourriture/id/ajouter`
  - Prend le `typeNourriture` a ajouter et l'insert dans la base
  - Prend le `prixNourriture` a ajouter et l'insert dans la base
  - Reste dans `configurationNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `POST /configuration-nourriture/id/ajouter-stade`
  - Prend le `configurationNourriture` a ajouter et l'insert dans la base
  - Reste dans `configurationNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `POST /configuration-nourriture/id/modifier`
  - Prend le `typeNourriture` a modifier puis le modifier et l'insert dans la base
  - Prend le `prixNourriture` a modifier puis le modifier et l'insert dans la base
  - Reste dans `configurationNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /configuration-nourriture/id/supprimer`
  - Supprime le `prixNourriture` qui ont idTypeNourriture = id du typeNourriture a supprimer
  - Supprime le `typeNourriture` par son id
  - Revenir dans `configurationNourriture/liste.html`

---

### 7.5 Page Thymeleaf

- [ ] Création de(s) page(s) pour le(s) vente(s) dans:
  - [ ] `configurationNourriture/liste.html`


---

## 8. Page "Stock nourriture"

### 8.1 Modèle — `MouvementStock (existe deja)`, `StockNourriture (existe deja)`, `TypeMouvementStock (existe deja)`

---

### 8.2 Repository — `MouvementStockRepository (existe deja)`, `StockNourritureRepository (existe deja)`, `TypeMouvementStockRepository (existe deja)`

---

### 8.3 Service — `TypeMouvementStockService (existe deja)`

- [ ] TypeMouvementStocStockNourritureServicekService
  - [ ] `List<StockNourriture> getAll()` — récupère toutes les StockNourriture

---

### 8.4 Controller — `StockNourritureController`

- [ ] `GET /stock-nourriture`
  - Prend la liste des `StockNourriture`
  - Prend la liste des `MouvementStock` : [date, typeNOuriture, motife(typeMvt), qunt, prix]
  - Prend la liste des `TypeMouvementStock`
  - Prend la liste des `TypeNourriture`
  - Afficher dans `stockNourriture/liste.html`

- [ ] `POST /stock-nourriture/id/ajouter`
  - Prend le `MouvementStock` a ajouter et l'insert dans la base
  - Mettre a jour le `StockNourriture` 
  - Reste dans `stockNourriture/liste.html`, la formulaire de modification est afficher par js
 / 
- [ ] `POST /stock-nourriture/id/modifier`
  - Prend le `MouvementStock` a modifier puis le modifier et l'insert dans la base
  - Mettre a jour le `StockNourriture` 
  - Reste dans `stockNourriture/liste.html`, la formulaire de modification est afficher par js

- [ ] `GET /stock-nourriture/id/supprimer`
  - Supprime le `MouvementStock` par son id
  - Revenir dans `stockNourriture/liste.html`

---

### 8.5 Page Thymeleaf

- [ ] Création de(s) page(s) pour le(s) vente(s) dans:
  - [ ] `stockNourriture/liste.html`


---

## 9. Page "Rentabilité"

### 9.1 Modèle — `Lot (existe deja)`, `MouvementStock (existe deja)`, `VaccinTraitement (existe deja)`, `CoutNourritureDTO`

- [ ] Model `CoutNourritureDTO` (type, quantitte, cout, part)

---

### 9.2 Repository — `LotRepository (existe deja)`, `MouvementStockRepository (existe deja)`, `VaccinTraitementRepository (existe deja)`

---

### 9.3 Service — `LotService`, `MouvementStockService`, `VaccinTraitementService`, `CoutNourritureDTOService`

- [ ] LotService
  - [ ] `double prixAchatToutLot()` — somme le prix d'achat de tout les lots

- [ ] MouvementStockService
  - [ ] `double depenseTotalNourriture()` — somme de tout les depense de nourriture acheter
  - [ ] `double argentDepenserPoussin()` — somme de tout les depense de nourriture acheter

- [ ] VaccinTraitementService
  - [ ] `double depenseTotalVaccin()` — somme de tout les depense de vaccination faite

- [ ] CoutNourritureDTOService
  - [ ] `List<CoutNourritureDTO> repartitionCoutNourriture()` — somme de tout les depense de vaccination faite
  - [ ] `double simmulationRentabilite(Lot lot, double prixVenteParPoussin)` — somme de tout les depense de vaccination faite

---

### 9.4 Controller — `RentabiliteController`
somme des cout de tout les vaccins
- [ ] `GET /rentabilite`
  - Prend le `prixAchatToutLot`
  - Prend le `depenseTotalNourriture`
  - Prend le `depenseTotalVaccin`
  - Calcul `l'investissement total`
  - Prend la liste des `repartitionCoutNourriture`
  - Prend la liste des `lot`
  - Afficher dans `rentabilite/index.html`

---

### 9.5 Page Thymeleaf

- [ ] Création de(s) page(s) pour le(s) vente(s) dans:
  - [ ] `rentabilite/index.html`


---

## 10. Page "Tableau de bord"

### 10.1 Modèle

---

### 10.2 Repository

---

### 10.3 Service — `LotService`, `MouvementStockService`, `VaccinTraitementService`, `CoutNourritureDTOService`

- [ ] LotService
  - [ ] `List<int> nbTotalPoussin()` — somme de tout les poussins restant et somme de tout les poussins initial et le nombre total de tout les poussins mort

- [ ] MouvementStockService
  - [ ] `double depenselNoUrritureParPoussin()` — somme de tout les depense de depense de nourriture faite

- [ ] VenteService
  - [ ] `double revenueTotatl()` — somme de tout les depense de depense de nourriture faite
  - [ ] `int nbPoussinVendue()` — somme de tout les depense de depense de nourriture faite

- [ ] VaccinTraitementService
  - [ ] `String prochainVaccin()` — somme de tout les depense de depense de nourriture faite
  - [ ] `int jourRestantProchainVaccination()` — somme de tout les depense de depense de nourriture faite
---

### 10.4 Controller — `DashboardController`
somme des cout de tout les vaccins
- [ ] `GET /tableau-de-board`
  - Prend le `nbTotalPoussin`
  - Prend le `depenseTotalNourriture`
  - Prend le `depenselNoUrritureParPoussin`
  - Prend le `revenueTotatl`
  - Prend le `nbPoussinVendue`
  - Prend le `prochainVaccin`
  - Prend le `jourRestantProchainVaccination`
  - Calcul `l'investissement total`
  - Prend la liste des `repartitionCoutNourriture`
  - Prend la liste des `stockNourriture`
  - Afficher dans `dashboard/index.html`

---

### 10.5 Page Thymeleaf

- [ ] Création de(s) page(s) pour le(s) vente(s) dans:
  - [ ] `dashboard/index.html`



causeMortalite, unite, typeMouvementStock, typeVaccintraitement, statutVaccinTraitement, statutLot


Ajouter notif (info) sur le detail d'un lot si elle est cloturé





    <div class="section-head">
      <h2>Activité récente</h2>
      <a href="consommation.html" class="btn btn-sm">Tout voir</a>
    </div>
    <div class="card" style="padding:0">
      <table>
        <thead>
          <tr>
            <th>Date</th>
            <th>Événement</th>
            <th>Détail</th>
            <th class="num">Montant</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td class="mono">08 août 2026</td>
            <td>Achat provende</td>
            <td>Provende croissance — 6 kg à 3 800 Ar/kg</td>
            <td class="num">22 800 Ar</td>
          </tr>
          <tr>
            <td class="mono">01 août 2026</td>
            <td>Consommation</td>
            <td>Provende croissance — 10 kg</td>
            <td class="num">45 000 Ar</td>
          </tr>
          <tr>
            <td class="mono">24 juil. 2026</td>
            <td>Consommation</td>
            <td>Provende démarrage — 4 kg</td>
            <td class="num">18 000 Ar</td>
          </tr>
          <tr>
            <td class="mono">22 juil. 2026</td>
            <td><span class="tag tag-neutral">Observation</span></td>
            <td>Les plumes commencent à pousser</td>
            <td class="num">—</td>
          </tr>
          <tr>
            <td class="mono">18 juil. 2026</td>
            <td>Entrée du lot</td>
            <td>Achat de 59 poussins à 40 000 Ar</td>
            <td class="num">2 360 000 Ar</td>
          </tr>
        </tbody>
      </table>
    </div>