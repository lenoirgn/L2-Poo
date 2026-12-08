# TP – Gestion des fournisseurs et des commandes

**Université de Lille – FST – Licence 2 Informatique**  
**UE : Programmation Orientée Objet**

**Nom :** Mamadou Radjaye Sow

## 1. Présentation du TP

Ce TP a pour objectif de mettre en pratique les concepts de la programmation orientée objet en Java.

Le programme permet de gérer un marché composé de plusieurs fournisseurs et de commandes. Les fournisseurs peuvent sélectionner des commandes selon différentes stratégies de choix, en fonction de leurs caractéristiques et des critères définis.

Ce travail permet notamment de manipuler :
- L'héritage et le polymorphisme ;
- Les classes et les interfaces ;
- Les collections Java (`List`, `Map`, etc.) ;
- Les exceptions ;
- Les tests unitaires avec JUnit.

## 2. Intelligence Artificielle générative

J'ai utilisé **ChatGPT (OpenAI)** pour m'aider à comprendre certains éléments de Java et à corriger des erreurs rencontrées pendant le développement.

Les prompts utilisés portaient notamment sur :
- « Comment afficher une Map en Java ? »
- « C'est quoi une Entry dans une Map ? »
- « Comment parcourir les clés et les valeurs d'une Map ? »
- Des demandes d'explication et de correction concernant les méthodes de gestion des fournisseurs et des commandes.

L'IA a été utilisée comme outil d'assistance pour comprendre le code et résoudre certaines difficultés.

## 3. État du travail

Tout fonctionne normalement.

## 4. Compilation du projet

Depuis le dossier du TP :

```bash
javac -sourcepath src src/market/*.java -d classes

```

## 5. Génération de la documentation

```bash
javadoc -sourcepath src src/market/*.java -d docs
```

La documentation générée se trouve dans le dossier `docs/`.

## 6. Compilation et exécution des tests

Compiler les tests :

```bash
javac -classpath junit-console.jar:classes test/market/*.java   
```

Exécuter tous les tests :

```bash
java -jar junit-console.jar -classpath test:classes -scan-classpath

```

## 7. Création du fichier JAR
```
jar cvfm market.jar manifest-tp9 -C classes .
```

## 8. Exécution du programme

Sans fichier JAR :

```bash
java -classpath classes market.marketMain
```

Avec fichier JAR :

```bash
java -jar market.jar
```

