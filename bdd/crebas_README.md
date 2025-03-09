Quand on génère un nouveau crebas, il y a quelques changements à faire dans le script pour que tout fonctionne correctement. 
Voici les changements à effectuer :

Changer les "DROP TABLE <Nom de la table>"
en 
"DROP TABLE IF EXISTS <Nom de la table> CASCADE"

Dans la table IMAGE, changer le type de la colonne "IMAGE" de "CHAR(254)" à "BYTEA"

Changer tous les "RESTRICT" en "CASCADE" pcq c'est rigolo des fois on void la base sans le faire exprès