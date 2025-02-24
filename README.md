# Matterleast

## Maven

Le projet run sous maven, il y a donc quelques prérequis pour le faire marcher :

- Ne pas oublier de maven sync avant tout, pour récupérer toutes les dépendances
- Faire attention à ne pas modifier le projet (si un `Matterleast.iml` apparait, vous avez fait une mauvaise manip, invalidez le cache de l'IDE et réimportez le projet)
- Faire attention à ne pas avoir de `src/main/webapp/WEB-INF/classes` avec des `.class` dans la source du projet, sinon maven les utilisera pour créer le `war` du projet
- pour compiler le projet : `mvn clean package` ou `mvn clean compile war:war` (les deux produiront un `war:exploded` et une archive `war`, les deux sont équivalents pour tomcat et peuvent être placés dans le dossier webapp, à la main ou avec un symlink)
- si `mvn clean` produit une erreur, fermez catalina, pour compiler avec catalina ouvert lancez `mvn package` (peut parfois faire des trucs bizarre, fermez catalina et compilez comme si dessus de temps en temps)
- ne pas oublier de créer un lien symbolique vers le `war exploded`:

Sous windows (depuis le dossier de la repo) :

```bash
New-Item -ItemType SymbolicLink -Path "$Env:CATALINA_HOME/webapps/backleast" -Target "$PWD/target/Matterleast-1.0.0"
```

Pour copier la clef ssh vers ma session:

```bash
type .ssh\id_rsa.pub | ssh gabriel.redouin-innecco.etu@tp.iutinfo.fr "cat >> .ssh/authorized_keys"
```
