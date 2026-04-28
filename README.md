# Jeu Devinette

## Description

Ce projet est un jeu en Java où l'utilisateur doit deviner un nombre aléatoire entre 1 et 100.

## Fonctionnement

* Génération d’un nombre aléatoire
* L’utilisateur entre un nombre
* Le programme indique si c’est trop grand ou trop petit
* Le joueur gagne s’il trouve le bon nombre
* Le joueur a 10 essais maximum

## Lancer le projet

### Avec Java

javac src/*.java
java -cp src Main

### Avec Docker

docker build -t jeudevinette .
docker run -it jeudevinette

## Technologies utilisées

* Java (JDK 21)
* Git
* Docker

## Auteur

Karidja Kone
