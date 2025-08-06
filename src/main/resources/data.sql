-- Category 데이터
INSERT INTO category (id, name) VALUES (1, '노트북');
INSERT INTO category (id, name) VALUES (2, '치약');

-- Product 데이터
INSERT INTO product (product_id, vendor_id, category_id, name, image_url) VALUES
                                                                              (101, 1, 1, '맥북 프로 14인치', 'https://thumbnail6.coupangcdn.com/thumbnails/remote/492x492ex/image/rs_quotation_api/vkgxk2g3/2da24f6eafe44bb997f620e65c6302ee.jpg'),
                                                                              (102, 1, 1, 'LG 그램 16인치', 'https://thumbnail8.coupangcdn.com/thumbnails/remote/492x492ex/image/vendor_inventory/dff5/56824e84c04d5c27342c161a0bd463ec7cc5394cd339e7e8b8d8548c72e7.jpg'),
                                                                              (103, 1, 2, '덴티스테 플러스화이트 치약', 'https://thumbnail9.coupangcdn.com/thumbnails/remote/492x492ex/image/vendor_inventory/3ec6/31f73ce367d50f83acb999d7463f2d502341d29a1f49fba1550d2b6228d0.jpg');

-- ProductOption 데이터
INSERT INTO product_option (id, name, price, stock, product_id) VALUES
                                                                    (1001, 'M3 8GB 512GB 스페이스 그레이', 2190000, 10, 101),
                                                                    (1002, 'M3 16GB 1TB 스페이스 그레이', 2890000, 5, 101),
                                                                    (2001, 'i5 8GB 256GB 화이트', 1370000, 20, 102),
                                                                    (2002, 'i5 16GB 256GB 화이트', 1590000, 10, 102),
                                                                    (3001, '100g x 3개', 18900, 100, 103),
                                                                    (3002, '160g x 2개', 21000, 80, 103);
