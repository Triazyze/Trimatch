**Jeu Principal**

Si l’utilisateur choisit de jouer, il peut sélectionner la difficulté :
- Facile
- Moyen
- Difficile

Il a ensuite devant lui une grille de 8 cases par 8 cases, avec 3, 4 ou 5 gemmes différentes réparties aléatoirement selon la difficulté choisie.

Le système s’assure qu’il y a au moins un match possible au début du jeu, en simulant en interne tous les matchs possibles. Le système s’assure également qu’il n’y a aucun match immédiat. S’il n’y a pas de match possible ou si un match est immédiat, la grille est réarrangée avant d’être construite et affichée au joueur.

Une fois le jeu commencé, l’utilisateur peut sélectionner une gemme et l’échanger avec une gemme adjacente.

Si un alignement de 3 gemmes ou plus est réalisé, verticalement ou horizontalement :
- Les gemmes correspondantes disparaissent
- La gravité s’applique, faisant tomber les gemmes situées au-dessus
- De nouvelles gemmes apparaissent en haut de la grille afin que le plateau ne soit jamais vide

Si aucune correspondance n’est possible sur la grille, celle-ci est automatiquement réarrangée afin de permettre de nouveaux matchs.

**Système De Score Et Conditions De Victoire**

Chaque correspondance augmente le score.

Pour chaque difficulté :
- Un objectif de score est défini
- Un nombre limité de coups est attribué

Si l’utilisateur atteint l’objectif avant d’épuiser ses coups, il gagne.  
S’il utilise tous ses coups sans atteindre l’objectif, il perd.

À la fin de la partie (victoire ou défaite), le score final et le nombre de coups restants sont affichés.

**Utilisation Et Édition Des Formes**

Si l’utilisateur choisit d’éditer les formes, il arrive sur un écran présentant les 5 gemmes de base :
- Rond
- Triangle
- Carré
- Pentagone
- Hexagone

L’utilisateur peut créer un nouveau “Set” de gemmes, en utilisant les formes et :
- Soit modifier les gemmes existantes
- Créer les gemmes à partir d’un canva blanc

Un “Set” correspond à un ensemble de formes utilisées pour générer la grille du jeu.

L’utilisateur peut choisir quel set utiliser pour jouer. Le jeu utilisera alors uniquement les formes contenues dans ce set.

**Persistance Des Données**

- Les sets et les gemmes sont enregistrés en base de données
- Un administrateur peut créer des sets utilisables par tous
- Un utilisateur peut créer et utiliser ses propres sets

Les formes pourront être dessinées de manière simple, dans un cadre défini.

**Système De Points Des Gemmes**

Chaque gemme possède une valeur en points.

| Forme | Points |
| --- | --- |
| Rond / Gemme Custom 1 | 100 |
| Triangle / Gemme Custom 2 | 300 |
| Carré / Gemme Custom 3 | 400 |
| Pentagone / Gemme Custom 4 | 500 |
| Hexagone / Gemme Custom 5 | 600 |

**Exemples**

- Un match de 3 ronds → 3 × 100 = 300 points
- Un match de 4 carrés → 4 × 400 = 1600 points

**MVP**

- L’utilisateur peut se connecter au site et jouer au jeu
- Si l’utilisateur choisit de jouer, il peut sélectionner sa difficulté et un set de gemmes, ce qui change le nombre et l’apparence des gemmes utilisées
- L’écran de jeu est une grille de 8 par 8, et contient 3, 4 ou 5 des gemmes sélectionnées, dans l’ordre et positionnées aléatoirement, parmi le set de gemmes que l’utilisateur a choisi
- L’utilisateur peut déplacer les gemmes et essayer de faire des matchs de 3 formes identiques ou plus, ce qui augmente son score
- L’utilisateur a un nombre limité de coups et un score à atteindre
- Des actions sont prises en compte après un match valide pour que la partie continue (apparition de nouvelles gemmes, mélange du tableau s’il n’y a pas de match possible)
- Si l’utilisateur atteint le score défini, il gagne, et il a un écran avec son score et son nombre de coups restants
- Si l’utilisateur épuise son nombre de coups et s’il n’a pas atteint le score défini, il perd, et il a l’écran avec son score

**MVP+**

- Customisation des gemmes par l’utilisateur
- Mode infini

**MVP++**

- Mode chronométré
- Modes avec règles et conditions de victoire différentes
- Système de power-ups déclenchés lors d’un match de 4 ou 5 formes
