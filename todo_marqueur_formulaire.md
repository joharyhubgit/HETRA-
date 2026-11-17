# To-do : clic sur la carte → nouveau marqueur + formulaire bâtiment

## 1. Préparation
- [ok] Dans `BatiementDAO` : remplacer `getInt` par `getDouble` pour latitude/longitude
- [ok] Dans `Batiment` : passer `latitude` et `longitude` en `double` (attributs, getters, setters)

## 2. Formulaire Swing (`fenetre.java`)
- [ok] Créer un `JPanel` formulaire
- [ok] Ajouter les champs : lot, surface, nombre d'étages, type de construction
- [ok] Ajouter deux champs latitude / longitude non modifiables
- [ok] Ajouter un bouton « Enregistrer »
- [ok] Placer le formulaire en `BorderLayout.NORTH`
- [ok] Garder la carte (`JFXPanel`) en `BorderLayout.CENTER`

## 3. Clic sur la carte (`Carte.html`)
- [ok] Ajouter `carte.on('click', ...)`
- [ok] Récupérer `e.latlng.lat` et `e.latlng.lng`
- [ok] Supprimer l'ancien marqueur temporaire s'il existe
- [ok] Créer le nouveau marqueur temporaire à l'endroit cliqué
- [ok] Vérifier : un clic sur un marqueur existant ne crée rien

## 4. Pont JavaScript → Java
- [ok] Créer une classe/objet Java avec une méthode publique `carteCliquee(double lat, double lng)`
- [ok] Garder une référence forte à cet objet (attribut de classe)
- [ok] Après `Worker.State.SUCCEEDED` : `moteur.executeScript("window")` → `setMember("javaApp", objet)`
- [ok] Dans `Carte.html` : appeler `javaApp.carteCliquee(lat, lng)` dans l'écouteur de clic

## 5. Remplir le formulaire
- [ok] Dans `carteCliquee` : utiliser `SwingUtilities.invokeLater`
- [ok] Écrire lat/lng dans les champs du formulaire

## 6. Enregistrement en base
- [ok] Créer `insertBatiment(Batiment b)` dans `BatiementDAO`
- [ok] Utiliser `PreparedStatement` avec `setDouble` pour lat/lng
- [ok] Faire le `commit`
- [ok] Bouton « Enregistrer » : lire les champs → créer `Batiment` → appeler le DAO

## 7. Après l'enregistrement
- [ok] Transformer le marqueur temporaire en marqueur permanent (ou recharger les marqueurs depuis la base)
- [ok] Vider le formulaire

## 8. Rappels
- [ok] Appels JavaFX (`executeScript`) dans `Platform.runLater`
- [ok] Appels Swing dans `SwingUtilities.invokeLater`
- [ok] `mvn clean compile` puis tester


Cree une table pour stocker les communes id et nom_commune et genere des data de test 3 communes aléatoires

ajoute un colonne id_commune dans batiment et attribue des commune aleatoires pour chaque batiment que tu generera les come données de test 5 batiements 

cree une classe commune avec comme attribut id_commune et nom_commune setters et getters
cree une classe communeDAO avec fonction{
    cree un fonction getNomCommune(id_commune){
        return le nom de la commune 
    }
    une fonction getAllcommune(){
        return un tableau de vecteur<commune>
    }
    cree une fonction getIdCommune(nom_commune){
        return Id de la commune
    }
}


au moment de la saisie dans formulaire.java ajoute un autre combox
appele la fonction qui prends tous la commune et ajoute le dans le combobox puis ajoute le combobox dans le formulaire d'ajout du batiment

lors du moment de l'insertion apppele la fonction de getidCommune pour que c'est l'id du commune qui sera dans la base

ajoute un bouton voir liste que lors ce qu'on clique dessus {
    cree une nouvelle fenetre liste.java extends jFRAMe dedans on recupere sous forme de table les batiements avec leurs commune 
    et ajoute le total de hetra 
}


cree un nouveau table pour stocker le surface batie de chaque etage etant donné que chaque etage les surfaces batie peuvent etre 
et la façon de calculer doit toujours respecter ce qui est dans la feuille de calcul
ensuite lors de l'input des informations necessaires au etages c'est apres qu'on a cliquer sur enregistrer que l'on demande a l'user de entrer les information sur les etages 





    