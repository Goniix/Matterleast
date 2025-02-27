INSERT INTO PICTURES (IID, IMAGE, IMAGE_TYPE) VALUES
                                  (0, 'pleindebytesomguneimage', 'png'),
                                  (1, 'pleindebytesomguneimage', 'png');

-- Utilisateurs simplifiés
INSERT INTO MLUSER (UID, IID, PSEUDO, EMAIL, PASSWORD) VALUES
                                                      ('U1', 0, 'Alice', 'alice@example.com', 'pass123'),
                                                      ('U2', 0, 'Bob', 'bob@example.com', 'pass456'),
                                                      ('U3', 0, 'Charlie', 'charlie@example.com', 'pass789');

-- Amitiés (relations bidirectionnelles)
INSERT INTO FRIEND_WITH (UID, FRIEND_UID) VALUES
                                              ('U1', 'U2'), ('U2', 'U1'),
                                              ('U1', 'U3'), ('U3', 'U1'),
                                              ('U2', 'U3'), ('U3', 'U2');

-- Groupes
INSERT INTO GROUPCHAT (OWNER_UID, IID, GROUP_NAME) VALUES
                                                  ('U1', 1, 'Projet X'),
                                                  ('U2', 1, 'Amis');

-- Membres des groupes (GID 1 et 2)
INSERT INTO MEMBER_OF (UID, GID) VALUES
                                     ('U1', 1), ('U2', 1), ('U3', 1),
                                     ('U1', 2), ('U2', 2), ('U3', 2);

-- Messages
INSERT INTO MESSAGE (AUTHOR_UID, SENT_IN_GID, CONTENT, DATE) VALUES
                                                                 ('U1', 1, 'Première réunion aujourdhui !', NOW()),
                                                                 ('U2', 1, 'Prêt à commencer 👍', NOW()),
                                                                 ('U3', 2, 'Pizza ce soir ? 🍕', NOW());