# To-do : clic sur la carte → nouveau marqueur + formulaire bâtiment

## 1. Préparation
- [ ] Dans `BatiementDAO` : remplacer `getInt` par `getDouble` pour latitude/longitude
- [ ] Dans `Batiment` : passer `latitude` et `longitude` en `double` (attributs, getters, setters)

## 2. Formulaire Swing (`fenetre.java`)
- [ ] Créer un `JPanel` formulaire
- [ ] Ajouter les champs : lot, surface, nombre d'étages, type de construction
- [ ] Ajouter deux champs latitude / longitude non modifiables
- [ ] Ajouter un bouton « Enregistrer »
- [ ] Placer le formulaire en `BorderLayout.NORTH`
- [ ] Garder la carte (`JFXPanel`) en `BorderLayout.CENTER`

## 3. Clic sur la carte (`Carte.html`)
- [ ] Ajouter `carte.on('click', ...)`
- [ ] Récupérer `e.latlng.lat` et `e.latlng.lng`
- [ ] Supprimer l'ancien marqueur temporaire s'il existe
- [ ] Créer le nouveau marqueur temporaire à l'endroit cliqué
- [ ] Vérifier : un clic sur un marqueur existant ne crée rien

## 4. Pont JavaScript → Java
- [ ] Créer une classe/objet Java avec une méthode publique `carteCliquee(double lat, double lng)`
- [ ] Garder une référence forte à cet objet (attribut de classe)
- [ ] Après `Worker.State.SUCCEEDED` : `moteur.executeScript("window")` → `setMember("javaApp", objet)`
- [ ] Dans `Carte.html` : appeler `javaApp.carteCliquee(lat, lng)` dans l'écouteur de clic

## 5. Remplir le formulaire
- [ ] Dans `carteCliquee` : utiliser `SwingUtilities.invokeLater`
- [ ] Écrire lat/lng dans les champs du formulaire

## 6. Enregistrement en base
- [ ] Créer `insertBatiment(Batiment b)` dans `BatiementDAO`
- [ ] Utiliser `PreparedStatement` avec `setDouble` pour lat/lng
- [ ] Faire le `commit`
- [ ] Bouton « Enregistrer » : lire les champs → créer `Batiment` → appeler le DAO

## 7. Après l'enregistrement
- [ ] Transformer le marqueur temporaire en marqueur permanent (ou recharger les marqueurs depuis la base)
- [ ] Vider le formulaire

## 8. Rappels
- [ ] Appels JavaFX (`executeScript`) dans `Platform.runLater`
- [ ] Appels Swing dans `SwingUtilities.invokeLater`
- [ ] `mvn clean compile` puis tester
