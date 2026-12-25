# Calcul matriciel en Java

## Contexte

Ce projet a été réalisé en 2ème année à l'EPF Saint-Nazaire, dans le cours Numérique 3.
Il reprend le TP « Calcul Matriciel » et utilise Git et GitHub pour suivre son avancement.

## Objectifs

- Manipuler des tableaux à deux dimensions en Java
- Découper un programme en fonctions
- Enregistrer chaque étape du projet avec Git

## Fonctionnalités

| Fonction | Rôle |
|---|---|
| `litMatrice` | Demande la taille et les valeurs d'une matrice |
| `afficheMatrice` | Affiche une matrice ligne par ligne |
| `additionne` | Additionne deux matrices de même taille |
| `multiplieParEntier` | Multiplie une matrice par un entier |
| `transpose` | Échange les lignes et les colonnes |
| `produit` | Multiplie deux matrices de tailles compatibles |

Le programme demande deux matrices et affiche leur produit.
Pour essayer une autre fonction, il faut l'appeler dans `main`.

## Lancer le programme

```
javac src/Matrice.java
java -cp src Matrice
```

## Exemple

Avec les matrices `1 2 / 3 4` et `5 6 / 7 8`, le programme affiche :

```
19 22
43 50
```

## Technologies utilisées

- Java 17
- Git et GitHub
- Visual Studio Code
