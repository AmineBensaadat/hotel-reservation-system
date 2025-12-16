# 🏨 Hotel Reservation System – Skypay Technical Test

## 📌 Description
Ce projet est une implémentation d’un système simplifié de réservation d’hôtel, réalisée dans le cadre du test technique Skypay.

Le système permet de :
- Gérer des utilisateurs avec un solde
- Gérer des chambres avec différents types et prix
- Réserver des chambres sur une période donnée
- Vérifier la disponibilité des chambres
- Mettre à jour le solde des utilisateurs
- Conserver l’historique des réservations même après modification des chambres

Aucune base de données ni repository n’est utilisé. Les données sont stockées en mémoire à l’aide de `ArrayList`.

---

## 🧱 Architecture & Design

### Entités principales
- **User**
    - id
    - balance

- **Room**
    - roomNumber
    - type (STANDARD, JUNIOR, SUITE)
    - pricePerNight

- **Booking**
    - Snapshot des informations de la chambre au moment de la réservation
    - userId
    - roomNumber
    - roomType
    - pricePerNight
    - checkIn / checkOut
    - totalPrice

Ce choix garantit que les réservations existantes ne sont jamais impactées par les mises à jour futures des chambres.

---

## ⚙️ Fonctionnalités

- Création des utilisateurs
- Création et mise à jour des chambres
- Réservation d’une chambre si :
    - l’utilisateur existe
    - la chambre existe
    - la chambre est disponible
    - le solde est suffisant
    - les dates sont valides
- Gestion des erreurs via des exceptions
- Affichage des réservations et des utilisateurs du plus récent au plus ancien

---

## 🧪 Test Case Implémenté

- Création de 3 chambres (Standard, Junior, Suite)
- Création de 2 utilisateurs
- Tentatives de réservation valides et invalides
- Mise à jour d’une chambre sans impacter les réservations existantes
- Affichage final des réservations et des utilisateurs

---

## 🚀 Lancement du projet

1. Ouvrir le projet dans IntelliJ IDEA
2. S’assurer que Java (JDK 11 ou 17) est installé
3. Lancer la classe `Main`
4. Consulter la sortie dans la console

---

## 🛠 Technologies

- Java
- IntelliJ IDEA
- Collections Java (`ArrayList`)
- Gestion des dates avec `Date` et `Calendar`

---

## 📄 Auteur

Projet réalisé dans le cadre du test technique **Skypay**.
