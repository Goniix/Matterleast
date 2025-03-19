# Matterleast

## How to

### Compilation et Maven

Le projet run sous maven, il y a donc quelques prérequis pour le faire marcher :

- Ne pas oublier de maven sync avant tout, pour récupérer toutes les dépendances
- Faire attention à ne pas modifier la structure du projet dans votre ide (si un `Matterleast.iml` apparait, vous avez
  fait une mauvaise manip,
  invalidez le cache de l'IDE et réimportez le projet)
- Faire attention à ne pas avoir de `src/main/webapp/WEB-INF/classes` avec des `.class` dans la source du projet, sinon
  maven les utilisera pour créer le `war` du projet
- les classes doivent être compilées dans le dossier de destination de maven, pour qu'il s'en serve pour package
- pour compiler le projet : `mvn clean package` ou `mvn clean compile war:war` (les deux produiront un `war:exploded` et
  une archive `war`, les deux sont équivalents pour tomcat et peuvent être placés dans le dossier webapp, à la main ou
  avec un symlink)
- si `mvn clean` produit une erreur, fermez catalina, pour compiler avec catalina ouvert lancez `mvn package` (peut
  parfois faire des trucs bizarre, fermez catalina et compilez comme si dessus de temps en temps)
- ne pas oublier de créer un lien symbolique vers le `war exploded`:

Sous windows (depuis le dossier de la repo) :

```bash
New-Item -ItemType SymbolicLink -Path "$Env:CATALINA_HOME/webapps/backleast" -Target "$PWD/target/Matterleast-1.0.0"
```

### Config de l'accès à la database

Par défaut, le projet utilise Jsch pour se connecter en ssh sur la database de l'IUT sur ma session (ce qui veut dire
que je dois avoir ajouté votre clé à ma session pour que vous puissiez utiliser le projet).

1. Si vous souhaitez utiliser la database de l'IUT, il faut exécuter pour copier la clef ssh vers ma session, car le
   serveur est sur ma session (il vous faut mon mot de passe) :

  ```bash
  type .ssh\id_rsa.pub | ssh gabriel.redouin-innecco.etu@tp.iutinfo.fr "cat >> .ssh/authorized_keys"
  ```

2. Si vous souhaitez utiliser Postgres en local, vous devez changer une ligne dans la classe `DS.java` (ligne 29
   normalement) :

```java
public static final String USED_DRIVER_CONFIG = SSH_DRIVER_CONFIG;
```

en

```java
public static final String USED_DRIVER_CONFIG = DEFAULT_DRIVER_CONFIG;
```

Matterleast utilisera les informations du fichier `config.postgres.properties`, que vous pouvez maintenant modifier pour
votre installation postgres.

Vous pouvez finalement recompiler avec `mvn clean package`

### Creation de la database

Dans le dossier `bdd` à la racine, il y a tous les modèles PowerAMC utilisés pour générer les scripts de création de
table (si vous souhaitez les régénérer, référez-vous à `crebas_README.md` pour plus d'informations).

Les scripts de génération sont déjà générés, et vous pouvez vous en servir pour générer les tables nécessaires :

- `bdd/crebas.sql` : (re)crée toutes les tables nécessaires
- `bdd/exampleData.sql` : ajoute des données d'exemple à ces tables

## Description

Matterleast, nommé après Mattermost mais pas vraiment, est une petite application en JAVA EE de chatting. Outre son
élégant habillage mauve,
elle dispose de toutes les fonctionnalités qu'on pourrait attendre d'une application de chat. Il est possible d'ajouter
vos amis dans l'application et de lancer des discussions avec eux.
Encore mieux, vous pouvez également créer des groupes avec eux. N'oublions pas, il est aussi possible d'envoyer des
images.

## MCD

![Screen du mcd](bdd/MCD-SCREENSHOT.png)

## MLD

![Screen du mld](bdd/MLD-SCREENSHOT.png)

## Requêtes pertinentes

- Tous les messages d'un groupe :
  ```sql
  SELECT mid, author_uid, sent_in_gid, content, date, mluser.pseudo AS author_pseudo, message.iid 
  FROM message INNER JOIN mluser ON message.author_uid = mluser.uid
  WHERE sent_in_gid = ?
  ORDER BY date
  ```
- Tous les utlisateurs d'un groupe
  ```sql
  SELECT g.gid, g.owner_uid, g.iid, g.group_name, g.isdm FROM member_of AS m INNER JOIN groupchat AS g ON g.gid = m.gid WHERE uid = ? AND g.isdm = FALSE
  ```
- Les amis d'un utilisateur
  ```sql
  SELECT mluser.uid AS uid, iid, pseudo, email, password FROM mluser INNER JOIN friend_with ON mluser.uid = friend_with.friend_uid WHERE friend_with.uid = ?
  ```
-

## Controllers

- AppFrame
    - GET : app.jsp
    - POST : ajout d'amis/de groupes
- Auth
    - GET : login.jsp
    - POST : authentification des user
- ImageServlet
    - GET : une image en utilisant son id
- Like
    - POST : like/unlike un message
- Logout
    - GET : invalidation de session
- MemberList
    - POST : manipulation des membres d'un groupe
- MessagesBox
    - GET : message_box.jsp
    - POST : envoi d'un message
- Signup
    - GET : signup.jsp
    - POST : ajout d'un nouvel utilisateur
- UserSettings
    - POST : validation/modification des infos utilisateur

## Points difficiles

### Maven

Maven a été très compliqué à gérer au début, car les applications java EE demandent une certaine configuration qui n'a
pas été simple à mettre en place. Cependant, une fois configuré correctement, il était très simple de compiler
l'application, un simple `mvn clean package` fait l'affaire.

### La gestion des image

### Gestion des listes de groupes et des canaux DM

La gestion des groupes a été compliquée à tous les niveaux. Côté affichage, trouver une présentation qui restait
réalisable dans le cadre d'une SAE tout en ne perdant pas trop en ergonomie était compliqué. Côté controller, c'était
une purge. Gérer la liste des membres d'un groupe en prenant compte que les groupes pouvaient aussi être des fils de
discussion directs (entre deux utilisateurs), sans oublier de restreindre les droits de modification en fonction des cas
était un problème majeur.

