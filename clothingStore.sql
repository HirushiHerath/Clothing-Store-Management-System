CREATE DATABASE clothingshopdb;
USE clothingshopdb;

SHOW TABLES;
SHOW COLUMNS FROM User;

DROP TABLE User;
SELECT * FROM User; 
SELECT * FROM User WHERE email ='heshanikavindya.herath@gmail.com';

SELECT * FROM top;
INSERT INTO top (name, price, image_url, quantity) VALUES
('ZIA TOP - GREEN EMBROIDERY', 3390.00, '/images/zia-green.jpg', 10),
('ANEESA TOP - CREAM', 2990.00, '/images/aneesatopcream.jpg', 15),
('ZIA TOP - WHITE', 3390.00, '/images/zia-white.jpg', 12),
('ANEESA TOP - WHITE', 2990.00, '/images/aneesa-white.jpg', 20),
('LEVI TOP - BLUE EMBROIDERY', 3390.00, '/images/levi-blue.jpg', 10),
('KANDY SHIRT-PINK WHITE', 3290.00, '/images/kandy-pink.jpg', 15),
('KANDY SHIRT-BLUE WHITE', 3290.00, '/images/kandy-blue.jpg', 12),
('LEVI TOP-CUTLON LINEN', 3390.00, '/images/levi-cutlon.jpg', 20),
('TAMPA SHIRT-NEON GEO PRINT', 3290.00, '/images/tampa.jpg', 10),
('ANIKA TOP-YELLOW LINEN', 3490.00, '/images/anika-yellow.jpg', 15),
('MIAMI TOP-WHITE', 2690.00, '/images/miami-white.jpg', 10),
('MIAMI TOP-CREAM', 2690.00, '/images/miami-cream.jpg', 15);

SELECT * FROM worktops;
INSERT INTO worktops(name, price, image_url, quantity) VALUES
('NARA TOP-PINK PRINT', 3390.00, '/images/worktops/nara-pink.jpg', 90),
('NARA TOP-YELLOW FLORAL', 2990.00, '/images/worktops/nara-yellow.jpg', 115),
('OLIVIA TOP-BLU COTTON', 3390.00, '/images/worktops/olivia-blue.jpg', 102),
('AMBER TOP-OFF WHITE', 3350.00, '/images/worktops/amber-white.jpg', 200),
('AMBER TOP-CREAM', 3350.00, '/images/worktops/amber-cream.jpg', 310),
('BRYN TOP-BLACK', 3350.00, '/images/worktops/bryn-black.jpg', 75),
('NARA TOP-BLACK EMBROIDERY', 3290.00, '/images/worktops/nara-black.jpg', 52),
('NARA TOP-MIDNIGHT FLORAL', 3390.00, '/images/worktops/nara-floral.jpg', 100),
('ARIA TOP-MUSTARD COLOR', 3290.00, '/images/worktops/aria-mustard.jpg', 80),
('AVALON TOP-NAVY BLUE', 1196.00, '/images/worktops/avalon-navy.jpg', 95),
('INAYA TOP-BEIGE', 1595.00, '/images/worktops/aria-white.jpg', 90);


SELECT * FROM tee;
DROP TABLE tee;
INSERT INTO tee(name, price, image_url, quantity) VALUES
('NYLE TEE-MYSTIC PURPLE', 1850.00, '/images/tees/nyle-purple.jpg', 90),
('NYLE TEE-AUTUMN YELLOW', 1850.00, '/images/tees/nyle-yellow.jpg', 115),
('NYLE TEE-PASTEL PINK', 1850.00, '/images/tees/nyle-pink.jpg', 102),
('EMMA TOP-BOTTLE GREEN', 2190.00, '/images/tees/emma-green.jpg', 200),
('LIA TEE-COFFEE BROWN', 2190.00, '/images/tees/lia-brown.jpg', 310),
('LIA TEE-COOKIE BROWN', 2190.00, '/images/tees/lia-cookie.jpg', 75),
('CORA TOP-MAROON', 2090.00, '/images/tees/cora-maroon.jpg', 52),
('CODY TOP-STONE BLUE', 1750.00, '/images/tees/cody-stone.jpg', 100);

SELECT * FROM casual_pants;
INSERT INTO casual_pants(name, price, image_url, quantity) VALUES
('DIEGO CARGO PANTS-LIGHT PURPLE', 4290.00, '/images/Casual pants/diego-light.jpg', 102),
('NOVARA PANT-BROWN', 3590.00, '/images/Casual pants/novara-brown.jpg', 75),
('NOVARA PANTS-NAVY BLUE', 3590.00, '/images/Casual pants/novara-navy.jpg', 80),
('NOVARA PANTS-GREEN', 3590.00, '/images/Casual pants/novara-green.jpg', 100),
('FLORINA PANTS', 3890.00, '/images/Casual pants/florina.jpg', 100),
('DIEGO CARGO PANT-LINEN WHITE', 2574.00, '/images/Casual pants/digeo-linen.jpg', 75);


SELECT * FROM workwear_pants;
INSERT INTO workwear_pants(name, price, image_url, quantity) VALUES
('GENOA BOOT LEG PANT-GREEN', 4190.00, '/images/workwear pants/genoa-green.jpg', 100),
('RIO PANT-WHITE', 4290.00, '/images/workwear pants/rio-white.jpg', 55),
('NORA PANT-NAVY BLUE', 4190.00, '/images/workwear pants/nora-navy.jpg', 100),
('RIO PANTS-BEIGE', 4190.00, '/images/workwear pants/rio-beige.jpg', 100),
('CAMDEN PANTS-DARK PLUM', 3990.00, '/images/workwear pants/camden-dark.jpg', 100),
('CAMDEN PANTS-OFF WHITE', 3990.00, '/images/workwear pants/camden-off.jpg', 95),
('CAIRO PANTS-DARK ASH',3990.00, '/images/workwear pants/cairo-dark.jpg', 100),
('RIO PANTS-SAFARI GREEN', 4190.00, '/images/workwear pants/rio-green.jpg', 100),
('CAIRO PANTS-RUBY RED', 3990.00, '/images/workwear pants/cairo-ruby.jpg', 95);

SELECT * FROM shorts;
DROP TABLE shorts;
INSERT INTO shorts(name, price, image_url, quantity) VALUES
('CAMILA SHORTS-STRIPES', 2850.00, '/images/shorts/camila-stripes.jpg', 100),
('CAMILA SHORTS-GREEN', 2850.00, '/images/shorts/camila-green.jpg', 100);

SELECT * FROM casual_dress;
INSERT INTO casual_dress(name, price, image_url, quantity) VALUES
('ODESSA DRESS-YELLOW PAISLEY',3590.00, '/images/Casual dresses/odessa-yellow.jpg', 102),
('MARLA DRESS-BLACK', 3790.00, '/images/Casual dresses/marla-black.jpg', 75),
('DARIA DRESS-DIAMOND PRINT', 3890.00, '/images/Casual dresses/daria-diamond.jpg', 80),
('ODESSA DRESS-BLUE FLORAL', 3790.00, '/images/Casual dresses/odessa-blue.jpg', 100),
('ODESSA DRESS-GREEN FLORAL', 3790.00, '/images/Casual dresses/odess-green.jpg', 100),
('ODESSA DRESS-MULTICOLOR', 3590.00, '/images/Casual dresses/odessa-multi.jpg', 75),
('ODESSA DRESS-CUTLON GREEN', 3790.00, '/images/Casual dresses/odessa-cutlon.jpg', 75);


INSERT INTO workwear_dress(name, price, image_url, quantity) VALUES
('REMY DRESS-OLIVE GREEN', 4190.00, '/images/Work Dress/remy-olive.jpg', 100);

ALTER TABLE top ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE worktops ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE tee ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE casual_pants ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE workwear_pants ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE shorts ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE casual_dress ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;
ALTER TABLE workwear_dress ADD COLUMN new_arrival BOOLEAN DEFAULT FALSE;

UPDATE top SET new_arrival = TRUE WHERE id =3;
UPDATE top SET new_arrival = TRUE WHERE id =10;
UPDATE top SET new_arrival = TRUE WHERE id=11;
UPDATE top SET new_arrival = TRUE WHERE id=12;
UPDATE tee SET new_arrival = TRUE WHERE id=7;
UPDATE tee SET new_arrival = TRUE WHERE id=8;
UPDATE casual_pants SET new_arrival = TRUE WHERE id=6;
UPDATE worktops SET new_arrival = TRUE WHERE id=11;

INSERT INTO new_arrivals_view (id, name, price, image_url, category)
SELECT id, name, price, image_url, 'Top' AS category FROM top WHERE new_arrival = TRUE
UNION
SELECT id, name, price, image_url, 'Worktop' AS category FROM worktops WHERE new_arrival = TRUE
UNION
SELECT id, name, price, image_url, 'Tee' AS category FROM tee WHERE new_arrival = TRUE
UNION
SELECT id, name, price, image_url, 'Casual Pants' AS category FROM casual_pants WHERE new_arrival = TRUE
UNION
SELECT id, name, price, image_url, 'Workwear Pants' AS category FROM workwear_pants WHERE new_arrival = TRUE
UNION
SELECT id, name, price, image_url, 'Shorts' AS category FROM shorts WHERE new_arrival = TRUE
UNION
SELECT id, name, price, image_url, 'Casual Dress' AS category FROM casual_dress WHERE new_arrival = TRUE;

ALTER TABLE new_arrivals_view DROP PRIMARY KEY,
ADD PRIMARY KEY (id, category);

SELECT * FROM new_arrivals_view;

ALTER TABLE top ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE worktops ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE tee ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE casual_pants ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE workwear_pants ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE shorts ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE casual_dress ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;
ALTER TABLE workwear_dress ADD COLUMN is_sale BOOLEAN DEFAULT FALSE;

ALTER TABLE top ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE top ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE tee ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE tee ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE worktops ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE worktops ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE casual_pants ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE casual_pants ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE workwear_pants ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE workwear_pants ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE shorts ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE shorts ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE casual_dress ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE casual_dress ADD COLUMN final_price DECIMAL(10,2);
ALTER TABLE workwear_dress ADD COLUMN discount DECIMAL(5,2);
ALTER TABLE workwear_dress ADD COLUMN final_price DECIMAL(10,2);

UPDATE top
SET is_sale = TRUE, discount = 10, final_price = price - (price * 0.10)
WHERE id IN (2, 5, 10,11);

UPDATE tee
SET is_sale = TRUE, discount = 10, final_price = price - (price * 0.15)
WHERE id IN (7, 8);

UPDATE worktops
SET is_sale = TRUE, discount = 10, final_price = price - (price * 0.15)
WHERE id IN (3, 6);

UPDATE casual_pants
SET is_sale = TRUE, discount = 10, final_price = price - (price * 0.15)
WHERE id IN ( 6);

SELECT * FROM top;
SELECT * FROM tee;
SELECT * FROM worktops;
SELECT * FROM casual_pants;
SELECT * FROM workwear_pants;
SELECT * FROM shorts;
SELECT * FROM casual_dress;
SELECT * FROM workwear_dress;
select * from shorts;
insert into short (
DROP TABLE cart;
SELECT * FROM cart;
ALTER TABLE cart ADD COLUMN image_url VARCHAR(255);
-- If you need to prevent NULL values
ALTER TABLE cart MODIFY COLUMN image_url VARCHAR(255) NOT NULL DEFAULT '/images/zia-green.jpg';