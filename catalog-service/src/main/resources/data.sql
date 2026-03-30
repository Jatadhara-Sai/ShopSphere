INSERT INTO product (product_id,name,base_price,preview_image) VALUES
(1,'TShirt',450,'tshirt.png'),
(2,'Handbag',1200,'handbag.png'),
(3,'Shoes',2300,'shoes.png'),
(4,'Pant',650,'pant.png'),
(5,'Notebook',250,'notebook.png');


INSERT INTO custom_option (id, type, value, price_adjustment, product_id) VALUES

(101, 'Sleeve', 'Full-hand', 100, 1),
(102, 'Sleeve', 'Half-hand', 50, 1),
(103, 'Material', 'Cotton', 150, 1),

(201, 'Color', 'Black', 200, 2),
(202, 'Color', 'White', 300, 2),
(203, 'Color', 'Red', 450, 2),

(301, 'Size', 'UK-9', 0, 3),
(302, 'Size', 'UK-10', 100, 3),
(303, 'Material', 'Leather', 500, 3),

(401, 'Fit', 'Slim Fit', 50, 4),
(402, 'Fit', 'Regular Fit', 0, 4),
(403, 'Waist', '32-inch', 0, 4),

(501, 'Cover', 'Hardcover', 120, 5),
(502, 'Paper', 'Ruled', 20, 5),
(503, 'Paper', 'Unruled', 0, 5);
