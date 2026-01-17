# Exemple du Design Pattern Template Method

Ce projet est une démonstration pratique du **Design Pattern Template Method**. Ce pattern comportemental définit le squelette d'un algorithme dans une classe de base, tout en laissant les sous-classes redéfinir certaines étapes spécifiques de cet algorithme sans en changer la structure globale.

C'est comme suivre une recette de cuisine (le *template*) où certains ingrédients (les *étapes*) peuvent être changés pour varier le plat final.

## Structure de notre exemple

L'implémentation est centrée autour de trois concepts clés :

### 1. La Classe Abstraite (`Template.java`)

C'est le cœur du pattern. Elle contient la **méthode template**, qui est la structure fixe de notre algorithme.

-   **`perform(int a, int b)`** : Cette méthode définit l'algorithme : elle initialise une boucle, appelle des méthodes pour obtenir des paramètres et effectuer des calculs, puis retourne un résultat.
-   **`param1()`** et **`compute(int a, int b)`** : Ce sont les étapes "variables" de l'algorithme. Elles sont déclarées `abstract`, forçant les sous-classes à fournir leur propre implémentation.


### 2. Les Classes Concrètes (`MoroccoTemplateImpl` et `SpainTemplateImpl`)

Ces classes héritent de `Template` et fournissent une implémentation spécifique pour les étapes abstraites.

-   `MoroccoTemplateImpl` définit `param1` à `3` et `compute` comme un calcul de racine carrée.
-   `SpainTemplateImpl` définit `param1` à `9` et `compute` comme une simple multiplication.


### 3. Le Client (`Main.java`)

Le client utilise les différentes implémentations via la référence de la classe abstraite `Template`. Il appelle toujours la même méthode `perform()`, mais le résultat varie en fonction de l'objet concret utilisé.


## Conclusion

Le Template Method est un pattern puissant pour :
- Éviter la duplication de code en factorisant la structure commune d'un algorithme.
- Fournir un cadre tout en permettant une flexibilité sur des points précis.
- Inverser le contrôle : la classe de base appelle les opérations de la sous-classe, et non l'inverse.
