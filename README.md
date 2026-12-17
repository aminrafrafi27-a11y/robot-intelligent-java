# 🤖 Robot Intelligent

![Java](https://img.shields.io/badge/Java-orange) ![Console](https://img.shields.io/badge/interface-console-blue) ![A*](https://img.shields.io/badge/algorithme-A*-green)

Un robot placé dans une grille doit rejoindre sa destination sans toucher les obstacles. Il calcule le **plus court chemin avec l'algorithme A\***, puis le parcourt case par case dans la console.

## 🎬 Exemple

```text
Départ              Arrivée

R X . . .           * X . . .
. X . X .           * X . X .
. . . X .           * * . X .
. . . . D           . * * * R
```

`R` robot · `D` destination · `X` obstacle · `*` chemin parcouru

## 🚀 Démarrage

```bash
git clone https://github.com/aminrafrafi27-a11y/robot-intelligent-java.git
cd robot-intelligent-java
javac -encoding UTF-8 -d bin src/module-info.java src/interfaces/*.java src/models/*.java src/main/*.java
java -cp bin main.Main
```

Le programme demande la taille de la grille, les obstacles, le départ et la destination. Les lignes et les colonnes commencent à **0**. Une saisie invalide est redemandée.

## 🧠 Comment ça marche

A* explore en priorité la case qui a le plus petit `f = g + h` :

- `g` : nombre de pas depuis le départ
- `h` : distance de Manhattan jusqu'à la destination

Le robot se déplace dans 4 directions, donc `h` ne surestime jamais la distance réelle : le chemin trouvé est toujours le plus court. Si la destination est inaccessible, le programme l'indique.

## 📁 Structure

| Fichier | Rôle |
|---|---|
| `main/Main.java` | Saisie et création de la grille |
| `interfaces/Deplacable.java` | Contrat de déplacement |
| `models/Robot.java` | Classe abstraite de base |
| `models/RobotIntelligent.java` | Déplacement et affichage |
| `models/AStarAlgorithm.java` | Calcul du chemin |
| `models/Obstacle.java` | Position d'un obstacle |

<details>
<summary>Voir le diagramme de classes</summary>

![Diagramme de classes](docs/diagramme_classes.png)

</details>

## 👥 Auteurs

Développé et amélioré par **Mohamed Amine Rafrafi**.

Version initiale : Nouira Mohamed et Srairi Youssef.
