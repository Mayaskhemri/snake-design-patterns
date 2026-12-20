# Snake – design patterns

Un jeu de Snake en Java Swing, construit autour des design patterns. Le joueur dirige un serpent au clavier face à des serpents au déplacement aléatoire.

Projet universitaire de Master 1 Informatique (Université d'Angers, 2026), réalisé seul par Mayas Khemri.

![Aperçu du jeu](docs/apercu.png)

## Design patterns

| Pattern | Où | Rôle |
| --- | --- | --- |
| MVC | `model`, `view`, `controller` | séparer le jeu, l'affichage et les commandes |
| Stratégie | `Strategy`, `ClavierStrategie`, `RandomStrategy` | comportement interchangeable de chaque serpent |
| État | `InitState`, `PlayingState`, `PausedState` | boutons actifs selon l'état du jeu |
| Observateur | `Game` et les vues | mise à jour de l'affichage à chaque tour |
| Patron de méthode | `Game`, `SnakeGame` | déroulé commun d'une partie |
| Fabrique | `AgentFactory` | création des serpents |

## Règles

- Le plateau est un tore : on sort d'un côté, on revient de l'autre.
- Un serpent meurt contre un mur ou son propre corps. Entre deux serpents, le plus grand gagne ; à taille égale, les deux meurent.
- Pomme : grandit d'une case, avec 20 % de chance de faire apparaître un bonus.
- Bonus (20 tours) : malade (ne mange plus), invincible (traverse les murs), ou boîte mystère (l'un des deux).

## Lancer

Avec un JDK, depuis la racine du dépôt :

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin test.TestSnake
```

Flèches du clavier pour se diriger ; boutons restart, play, step, pause et curseur de vitesse. La carte se change dans `src/test/TestSnake.java` (fichiers du dossier `layouts/`).

Les images, les cartes et une partie des classes utilitaires ont été fournies dans le cadre du cours.
