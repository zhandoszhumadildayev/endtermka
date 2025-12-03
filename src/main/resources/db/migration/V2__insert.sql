INSERT INTO t_dungeon (name, difficulty) VALUES
('The Labyrinth of Shadows', 'Hard'),
('Goblin Caves', 'Easy'),
('Dragon Peak', 'Extreme');

INSERT INTO t_hero (name, level, dungeon_id) VALUES
('Aragorn', 15, 1),
('Legolas', 12, 1),
('Frodo', 5, 2);

INSERT INTO t_monster (name, power, dungeon_id) VALUES
('Minotaur', 150, 1),
('Goblin', 20, 2),
('Orc Chieftain', 80, 1),
('Small Bat', 5, 2);