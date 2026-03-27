SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE shape;
TRUNCATE TABLE gem_skin_set_skins;
TRUNCATE TABLE gem_skin_set;
TRUNCATE TABLE gem_skin;

SET FOREIGN_KEY_CHECKS = 1;

INSERT IGNORE INTO gem_skin (id, name) VALUES (1, 'Skin Vide');
INSERT IGNORE INTO gem_skin (id, name) VALUES (2, 'Skin Exemple');

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, radius, gem_skin_id)
VALUES ('CIRCLE', 'circle', 'red', 0, 0, 5, 2);

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, length, width, gem_skin_id)
VALUES ('RECTANGLE', 'rectangle', 'green', 0, 0, 6, 4, 2);

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, side, gem_skin_id)
VALUES ('TRIANGLE', 'triangle', 'blue', 0, 0, 3, 2);

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, radius, gem_skin_id)
VALUES ('CIRCLE', 'circle', 'yellow', 1, 1, 4, 2);

/* Gemmes de base */
INSERT IGNORE INTO gem_skin_set (id, name) VALUES (1, 'Set de base');

INSERT IGNORE INTO gem_skin (id, name) VALUES (3, 'ROND');
INSERT IGNORE INTO gem_skin (id, name) VALUES (4, 'RECTANGLE');
INSERT IGNORE INTO gem_skin (id, name) VALUES (5, 'TRIANGLE');

INSERT IGNORE INTO gem_skin_set_skins (gem_skin_set_id, gem_skin_id) VALUES (1, 3);
INSERT IGNORE INTO gem_skin_set_skins (gem_skin_set_id, gem_skin_id) VALUES (1, 4);
INSERT IGNORE INTO gem_skin_set_skins (gem_skin_set_id, gem_skin_id) VALUES (1, 5);

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, radius, gem_skin_id)
VALUES ('CIRCLE', 'circle', 'yellow', 0, 0, 50, 3);

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, length, width, gem_skin_id)
VALUES ('RECTANGLE', 'rectangle', 'green', 0, 0, 100, 100, 4);

INSERT IGNORE INTO shape (shape_type, shape_name, shape_color, x, y, side, gem_skin_id)
VALUES ('TRIANGLE', 'triangle', 'blue', 0, 0, 100, 5);