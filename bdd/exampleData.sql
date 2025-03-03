INSERT INTO PICTURE (image) VALUES
                                ('pp_de_base'),
                                ('image_de_groupe_de_base');

-- Utilisateurs simplifiés
INSERT INTO MLUSER (UID, IID, PSEUDO, EMAIL, PASSWORD) VALUES
                                                      ('U1', 1, 'Alice', 'alice@example.com', 'pass123'),
                                                      ('U2', 1, 'Bob', 'bob@example.com', 'pass456'),
                                                      ('U3', 1, 'Charlie', 'charlie@example.com', 'pass789');

-- Amitiés (relations bidirectionnelles)
INSERT INTO FRIEND_WITH (UID, FRIEND_UID) VALUES
                                              ('U1', 'U2'), ('U2', 'U1'),
                                              ('U1', 'U3'), ('U3', 'U1'),
                                              ('U2', 'U3'), ('U3', 'U2');

-- Groupes
INSERT INTO GROUPCHAT (OWNER_UID, IID, GROUP_NAME, ISDM) VALUES
                                                  ('U1', 2, 'Projet X', FALSE),
                                                  ('U2', 2, 'Amis', FALSE);

-- Membres des groupes (GID 1 et 2)
INSERT INTO MEMBER_OF (UID, GID) VALUES
                                     ('U1', 1), ('U2', 1), ('U3', 1),
                                     ('U1', 2), ('U2', 2), ('U3', 2);

-- Messages
INSERT INTO MESSAGE (AUTHOR_UID, SENT_IN_GID, CONTENT, DATE) VALUES
                                                                 ('U1', 1, 'Première réunion aujourdhui !', NOW()),
                                                                 ('U2', 1, 'Prêt à commencer 👍', NOW()),
                                                                 ('U3', 2, 'Pizza ce soir ? 🍕', NOW());