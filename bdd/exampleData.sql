INSERT INTO PICTURE (image) VALUES
                                (decode('iVBORw0KGgoAAAANSUhEUgAAASwAAAEsCAMAAABOo35HAAAAAXNSR0IArs4c6QAAABJQTFRF5ujo2drczc7Qubu9sbO2qqyvD7gEwwAAA9dJREFUeJzt1lFS20AUBVGq2P+eUxjLCQnGr4nsRuPuBUzpno/RvLxUVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVV1TP0+iH7a35sr9ezP+1n9QVUYH82gMrr1Fzq6b0o1fN6fUvqObm+T/V0XP9H9Vxc/2/1NFy7UD2J1l5WT8C1I9XyWvtaLc21O9XCWvewWpXrTlZLat3NakGtO1otp3VXq7W07ky1ltb9sdbReoDVMloPsVpE60FWS2g9zGoBrMdZLaD1SKyjaz3U6uBaD7Y6NNajrQ6t9Xis42oJVmE9g5ZidVAtySqs1bU0q7DW1hKtwlpZS7UKa2GtsObJVmGtqmVThRXW3bIJ5tlSrwfCsqHesg3G2VCnbIRpttMpG2Ga7XTKRhhmM71nKwyzmd6zFYbZTOdshlm20jmbYZatdM5mGGUjbdkOo2ykLdthlI20ZTuMspG2bIdRNtIlG2KSbbRlO4yykS7ZEJNso0s2xCTb6JINMck2umRDTLKNLtkQk2yjSzbEJNvokg0xyTbash1G2UiXbIhJttGW7TDKRtqyHUbZSFu2wygbact2mGUrnbMZZtlK52yGWbbSOZthlq30nq0wzGZ6z1aYZjudshGm2U6nbIRpttMpG2Ga7fSWbTDPlnoNC2UTzLOljmQVFsq2CmtRK13Lns8KC5QVKSxQVqSwQFmRwgJlRQqLlBUoLFJWoKxIYZGyImUFyooUFikrUlakrEhZkbIiZUXKipQVKStSVqSoUFmRsiJFhcoKFRUpKlRUqKhQUbGiYiXFCgoWFC+mqqrDtte1vf71v9dfbvnf5X6PguWfF7u9NZd/te72Nr960DJe1xeylV+fswLXjYXTnTsd86Mbbfx66w5HHCK0c6fszd/NsDool0R1RC6R6nBcstWRtGypUzbCMJvpnM0wyTb6nS1xO1voQzbGjWyev7I5vsq2+Tdb5Hq2zGfZJteyXT7PVvk8W+VqNswn2STXs2X+zRb5Mhvnr2yOG9k8H7IxbmYD/ZFNcTtb6He2xCTb6JINMcpGOmczDLOZTtkI42yolwNZ/QAsW4BkWx0Ky9ay58OyAoVFyooUFigrUlagsEhZkcICZQUKi5QVKSxQVqCwSFmBwiKFBcqKFBYoLFBWpLBAYYGyIoUFCguUFSgsUligsEBZgcIihQUKCxQWKCxQVqCwQGGRwgKFBQoLFBYoLFBYoLBAYYHCAoUFCgsUFigsUFigsEBhgcIChQUKCxQWKCxQWKCwQGGBwgKFBQoLFBYoLFBYoLBAYYHCAoUFCgsUFigsUFigsEBhgeD2XwHJmvJbGUXyAAAAAElFTkSuQmCC', 'base64'));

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
                                                  ('U1', 1, 'Projet X', FALSE),
                                                  ('U2', 1, 'Amis', FALSE);

-- Membres des groupes (GID 1 et 2)
INSERT INTO MEMBER_OF (UID, GID) VALUES
                                     ('U1', 1), ('U2', 1), ('U3', 1),
                                     ('U1', 2), ('U2', 2), ('U3', 2);

-- Messages
INSERT INTO MESSAGE (AUTHOR_UID, SENT_IN_GID, CONTENT, DATE) VALUES
                                                                 ('U1', 1, 'Première réunion aujourdhui !', NOW()),
                                                                 ('U2', 1, 'Prêt à commencer 👍', NOW()),
                                                                 ('U3', 2, 'Pizza ce soir ? 🍕', NOW());