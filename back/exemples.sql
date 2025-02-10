-- Insertion des utilisateurs
INSERT INTO "USER" (UID, PSEUDO) VALUES
('u1', 'Alice'),
('u2', 'Bob'),
('u3', 'Charlie'),
('u4', 'David'),
('u5', 'Eve');

-- Création des groupes (GID auto-incrémenté)
INSERT INTO GROUPCHAT (UID, NAME) VALUES
('u1', 'Dev Team'),   -- GID 1
('u2', 'Gaming'),     -- GID 2
('u3', 'Study Group');-- GID 3

-- Association des membres aux groupes
INSERT INTO BELONGS_TO (UID, GID) VALUES
-- Groupe Dev Team (1)
('u1', 1),
('u2', 1),
('u3', 1),
('u4', 1),
-- Groupe Gaming (2)
('u2', 2),
('u1', 2),
('u5', 2),
-- Groupe Study Group (3)
('u3', 3),
('u4', 3),
('u5', 3);

-- Création des relations d'amitié bidirectionnelles
INSERT INTO FRIENDS (USE_UID, UID) VALUES
-- Alice (u1) est amie avec Bob (u2) et Charlie (u3)
('u1', 'u2'), ('u2', 'u1'),
('u1', 'u3'), ('u3', 'u1'),
-- Bob (u2) est ami avec David (u4)
('u2', 'u4'), ('u4', 'u2'),
-- Eve (u5) est amie avec Alice (u1) et Charlie (u3)
('u5', 'u1'), ('u1', 'u5'),
('u5', 'u3'), ('u3', 'u5');

-- Insertion des messages (MID auto-incrémenté)
INSERT INTO MESSAGE (CONTENT, UID, GID, DATE) VALUES
('Hello everyone!', 'u1', 1, '2024-03-01'),
('Hi Alice!', 'u2', 1, '2024-03-01'),
('Gaming tonight?', 'u2', 2, '2024-03-02'),
('I''m in!', 'u5', 2, '2024-03-02'),
('Study session tomorrow?', 'u3', 3, '2024-03-03');