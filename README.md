# TP 15 : Expressions Lambda en Java

## Fondamentaux et Concepts Avancés de la Programmation Java

**Plateforme :** MLIAEdu  
**Étudiant :** Hamza Id El Baz   
**Année universitaire :** 2026–2027  

---

## 1. Présentation du TP

Ce TP a pour objectif de découvrir et de maîtriser les expressions Lambda introduites dans Java 8. Elles permettent d'écrire un code plus court, plus lisible et plus flexible, notamment lorsqu'on utilise les interfaces fonctionnelles et l'API Stream.

## 2. Objectifs pédagogiques

- Comprendre le fonctionnement des expressions Lambda.
- Créer et utiliser des interfaces fonctionnelles.
- Découvrir le package `java.util.function`.
- Utiliser `Predicate`, `Function`, `Consumer` et `Supplier`.
- Comprendre les références de méthodes.
- Manipuler les collections avec l'API Stream.
- Utiliser les expressions Lambda pour traiter des fichiers.
- Simplifier et optimiser le code Java.

## 3. Notions fondamentales
<img width="1920" height="1080" alt="Screenshot 2026-12-09 075042" src="https://github.com/user-attachments/assets/d6e6d621-2b00-4844-a1ca-0089e07df1ed" />
<img width="1920" height="1080" alt="Screenshot 2026-12-09 075024" src="https://github.com/user-attachments/assets/41833096-6848-4330-9e36-b6db042dbff4" />
<img width="1920" height="1080" alt="Screenshot 2026-12-09 074949" src="https://github.com/user-attachments/assets/f5831a57-4259-4c55-b765-36efdf12d0e1" />
<img width="1920" height="1080" alt="Screenshot 2026-12-09 074933" src="https://github.com/user-attachments/assets/53f72d10-9510-41b7-99db-5535ba30f718" />
<img width="1920" height="1080" alt="Screenshot 2026-12-09 074905" src="https://github.com/user-attachments/assets/1d06607d-a457-4079-9e37-32bfb4648e03" />

### 3.1. Expression Lambda

Une expression Lambda permet d'implémenter une méthode d'une interface fonctionnelle sans créer une classe complète.

Syntaxe générale :

```java
(parametres) -> expression
```

Exemple :

```java
Calculateur addition = (a, b) -> a + b;
```

### 3.2. Interface fonctionnelle

Une interface fonctionnelle contient une seule méthode abstraite.

Exemple :

```java
@FunctionalInterface
public interface Calculateur {
    int calculer(int a, int b);
}
```


```

**Résultat :**

```text
Addition : 8
Multiplication : 15
```

**Résultat :**

```text
4 est pair ? true
Double de 5 : 10
Message : Bonjour
```
**Explication :**

- `Files.list()` : récupère les fichiers du dossier.
- `filter()` : sélectionne uniquement les fichiers Java.
- `mapToLong()` : transforme chaque fichier en nombre de lignes contenant TODO.
- `Files.lines()` : lit le contenu du fichier ligne par ligne.
- `count()` : compte les lignes correspondantes.
- `sum()` : calcule le nombre total.

**Remarque :** cette version compte les lignes contenant TODO, et non chaque occurrence individuelle du mot.

## 6. Environnement de développement

- Langage : Java
- Version recommandée : Java 11 ou supérieure
- IDE : IntelliJ IDEA, Eclipse ou Visual Studio Code
- Bibliothèques : `java.util.function`, `java.util.stream`, `java.nio.file`

## 7. Conclusion

Ce TP permet de comprendre l'importance des expressions Lambda dans la programmation Java moderne.

Grâce aux interfaces fonctionnelles et à l'API Stream, il devient possible d'écrire des programmes plus simples, plus lisibles et plus efficaces.

Les exercices pratiques montrent comment appliquer ces concepts dans des situations concrètes, notamment les calculs mathématiques, les transformations de données et l'analyse de fichiers.

---

**Auteur : Hamza Id El Baz**  
**TP 15 – Expressions Lambda en Java**  
**MLIAEdu – 2026–2027**
