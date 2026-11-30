# TP8 - Programmation Orientée Objet

Nom : Mamadou Radjaye Sow

## Présentation du TP

Ce TP porte sur la programmation orientée objet en Java.
Il permet de mettre en pratique l'héritage, le polymorphisme,
les classes spécialisées et la gestion des informations.

Le programme simule un système de diffusion de news avec
différents types de lecteurs, notamment les lecteurs spécifiques,
les lecteurs de news récentes et les flux de breaking news.

## Intelligence Artificielle générative

J'ai utilisé ChatGPT pour m'aider à comprendre certains concepts
de programmation Java, corriger des erreurs de compilation


## Fonctionnalités

- Lecteurs de news classiques.
- Lecteurs spécifiques avec mot-clé.
- Lecteurs spécifiques de news récentes.
- Flux de breaking news.

## Compilation

javac -sourcepath src src/press/*.java -d classes

## Documentation

javadoc -sourcepath src -subpackages press -d docs

## Tests

javac -classpath junit-console.jar:classes test/press/*.java -d test-classes

java -jar junit-console.jar -classpath test-classes:classes -scan-classpath

## Création du jar

jar cvfm tp8.jar manifest-tp8 -C classes .

## Exécution

Sans jar :

java -classpath classes press.NewsMain

Avec jar :

java -jar tp8.jar