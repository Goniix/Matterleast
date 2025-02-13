-- Sélectionner tous les messages d'un groupe
SELECT *
FROM MESSAGE
WHERE sent_in_gid = 1
ORDER BY DATE DESC;

-- Envoyer un message dans un groupe
INSERT INTO MESSAGE (
    author_uid, sent_in_gid, DATE, CONTENT
) VALUES (
    1, 1, '2222-02-22 22:22:22', 'Hello world!'
);

-- Supprimer un message
DELETE FROM MESSAGE
WHERE MID = 1;

-- Sélectionner tous les groupes d'un utilisateur
SELECT GID
FROM member_of
WHERE UID = 1;

-- Sélectionner tous les amis d'un utilisateur
SELECT friend_uid
FROM friend_with
WHERE uid = 1;

-- Ajouter un ami
INSERT INTO friend_with (
    uid, friend_uid
) VALUES (
    1, 2
);

-- Supprimer un ami
DELETE FROM friend_with
WHERE uid = 1 AND friend_uid = 2;

