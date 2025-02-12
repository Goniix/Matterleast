-- Sélectionner tous les messages d'un groupe
SELECT *
FROM MESSAGE
WHERE GID = 1
ORDER BY DATE DESC;

-- Envoyer un message dans un groupe
INSERT INTO MESSAGE (
    UID, GID, DATE, CONTENT
) VALUES (
    1, 1, '2020-01-01 00:00:00', 'Hello world!'
);

-- Supprimer un message
DELETE FROM MESSAGE
WHERE MID = 1;

-- Sélectionner tous les groupes d'un utilisateur
SELECT GID
FROM BELONGS_TO
WHERE UID = 1;

-- Sélectionner tous les amis d'un utilisateur
SELECT UID2
FROM FRIENDS
WHERE UID1 = 1;

-- Ajouter un ami
INSERT INTO FRIENDS (
    UID1, UID2
) VALUES (
    1, 2
);

-- Supprimer un ami
DELETE FROM FRIENDS
WHERE UID1 = 1 AND UID2 = 2;

