-- Example data for MLUSER table
INSERT INTO MLUSER (UID, PSEUDO, EMAIL, PASSWORD) VALUES
('user1', 'Alice', 'alice@example.com', 'pass123'),
('user2', 'Bob', 'bob@example.com', 'bobpass'),
('user3', 'Charlie', 'charlie@email.com', 'charlie123'),
('user4', 'Dana', 'dana@domain.com', 'dana_password');

-- Example data for GROUPCHAT table
-- GID is auto-generated (1, 2, 3)
INSERT INTO GROUPCHAT (UID, NAME) VALUES
('user1', 'Dev Team'),    -- GID 1
('user2', 'Gaming'),      -- GID 2
('user3', NULL);          -- GID 3 (unnamed group)

-- Example data for BELONGS_TO table
-- Assign users to groups
INSERT INTO BELONGS_TO (UID, GID) VALUES
-- Members of Dev Team (GID 1)
('user1', 1),  -- Admin
('user2', 1),
('user3', 1),
-- Members of Gaming (GID 2)
('user2', 2),  -- Admin
('user4', 2),
-- Members of unnamed group (GID 3)
('user3', 3);  -- Admin

-- Example data for FRIENDS table (mutual friendships)
INSERT INTO FRIENDS (MLU_UID, UID) VALUES
-- Alice (user1) friends with Bob (user2) and Charlie (user3)
('user1', 'user2'), ('user2', 'user1'),
('user1', 'user3'), ('user3', 'user1'),
('user1', 'user4'), 
-- Bob (user2) friends with Dana (user4)
('user2', 'user4'), ('user4', 'user2');

-- Example data for MESSAGE table
-- MID is auto-generated
INSERT INTO MESSAGE (CONTENT, UID, GID, DATE) VALUES
('Hello everyone!', 'user1', 1, '2023-10-05'),       -- Alice in Dev Team
('Hi Alice!', 'user2', 1, '2023-10-05'),            -- Bob in Dev Team
('Anybody up for a game?', 'user2', 2, '2023-10-06'),-- Bob in Gaming
('Sure!', 'user4', 2, '2023-10-06'),                -- Dana in Gaming
('Testing...', 'user3', 3, '2023-10-07');           -- Charlie in unnamed group