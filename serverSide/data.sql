INSERT INTO userdata (username, first_name, last_name, date_of_birth, user_email, phone_number, wage)
VALUES ('tester1', 'Mr', 'Tester', '2000-01-01', 'john.doe@example.com', '111111111', 1000000),
       ('johnd', 'John', 'Doe', '1990-02-13', 'john.doe@example.com', '123456789', 1000),
       ('janed', 'Jane', 'Doe', '1995-02-15', 'jane.doe@example.com', '987654321', 1200)
    ON CONFLICT (username) DO NOTHING;
    
INSERT INTO category (category_name, description)
VALUES ('Fruit', 'Fresh fruits'),
       ('Milk products', 'Products made from milk with 13% fat')
    ON CONFLICT (category_name) DO NOTHING;

INSERT INTO product (product_name, price_per_unit_type, currency, unit_type, manufacturer, last_update)
VALUES ('Kiwi', 10, 'USD', 'Kilo', 'Africa', '2023-11-11'),
       ('Banana', 4, 'USD', 'Piece', 'Africa', '2024-1-1'),
       ('Yogurt florian', 2, 'USD', 'Piece', 'Olma', CURRENT_DATE),
       ('Chocolate milk', 4, 'USD', 'Piece', 'Mullermilch', CURRENT_DATE)
    ON CONFLICT (product_name) DO NOTHING;
