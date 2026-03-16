INSERT INTO gem_skin (name) VALUES ('Skin Vide');
INSERT INTO gem_skin (name) VALUES ('Skin Exemple');

INSERT INTO shape (shape_type, shape_name, shape_color, x, y, radius, gem_skin_id)
VALUES ('CIRCLE', 'circle', 'red', 0, 0, 5, 2);

INSERT INTO shape (shape_type, shape_name, shape_color, x, y, length, width, gem_skin_id)
VALUES ('RECTANGLE', 'rectangle', 'green', 0, 0, 6, 4, 2);

INSERT INTO shape (shape_type, shape_name, shape_color, x, y, side, gem_skin_id)
VALUES ('TRIANGLE', 'triangle', 'blue', 0, 0, 3, 2);

INSERT INTO shape (shape_type, shape_name, shape_color, x, y, radius, gem_skin_id)
VALUES ('CIRCLE', 'circle', 'yellow', 1, 1, 4, 2);
