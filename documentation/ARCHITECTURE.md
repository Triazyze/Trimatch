# Architecture — TriMatch

Ce document décrit l’architecture du projet, le modèle de données et l’état initial de la base.

---

## Arborescence (backend)

```
backend/src/main/java/fr/trimatch/backend
├── controller
├── service
├── repository
├── model
│   ├── basicShapes
│   ├── game
│   └── skins
├── dto
└── exception
```

**Packages principaux (backend)** :
- `controller` : endpoints REST (`GemSkinController`, `GemSkinSetController`, `ShapeController`)
- `service` : logique métier et validations
- `repository` : accès BDD via Spring Data JPA
- `model` : entités JPA + modèles métier
- `dto` : objets d’entrée/sortie API
- `exception` : gestion d’erreurs globales

**Flux standard** :
`Controller` → `Service` → `Repository` → `BDD`

---

## Modèle de données

### Entités principales

**Shape** (héritage single table)
- Classe abstraite `Shape`
- Sous‑types : `Circle`, `Rectangle`, `TriangleEquilateral`
- Stockée dans **une seule table** avec colonne discriminante `shape_type`

**GemSkin**
- Un skin de gemme (ex: "Rubis", "Gemme de feu")
- Contient plusieurs formes (`Shape`)
- Appartient à un ou plusieurs sets (`GemSkinSet`)

**GemSkinSet**
- Regroupe plusieurs `GemSkin`
- Relation Many‑to‑Many via la table `gem_skin_set_skins`

### Relations

- `GemSkin` **1 → N** `Shape`
- `GemSkin` **N ↔ N** `GemSkinSet` (table de jointure `gem_skin_set_skins`)

---

## BDD (schéma)

Le schéma actuel est visible ici :
`documentation/Database.png`

---

## Données initiales (data.sql)

Au démarrage, la base contient :
- un **skin vide** et un **skin exemple** avec quelques formes
- 3 skins de base : **ROND**, **RECTANGLE**, **TRIANGLE**
- un **set de base** qui regroupe les 3 skins de base

Ces données servent d’exemples et le set de base est le set utilisé par défaut par le jeu.

---

## Notes rapides

- `spring.jpa.hibernate.ddl-auto=update` : conserve les données existantes
- `spring.sql.init.mode=always` : exécute `data.sql` au démarrage
- Swagger : `/swagger-ui/index.html`
