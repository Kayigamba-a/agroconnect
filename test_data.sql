USE agrimarket;

INSERT INTO Users (full_name, phone_number, password, role, account_status, location) VALUES
('Iris Kayigamba Umurerwa', '0783006224', 'admin123', 'ADMIN', 'APPROVED', 'Kigali'),
('Farmer Alice', '0788000002', 'farmer123', 'FARMER', 'APPROVED', 'Huye'),
('Buyer Bob', '0788000003', 'buyer123', 'BUYER', 'APPROVED', 'Musanze'),
('Market Officer Mary', '0788000004', 'market123', 'MARKET_OVERSIGHT', 'APPROVED', 'Kigali'),
('Gov Officer Grace', '0788000005', 'gov123', 'GOVERNMENT', 'APPROVED', 'Kigali'),
('Pending Seller Paul', '0788000006', 'pending123', 'FARMER', 'PENDING', 'Rubavu')
ON DUPLICATE KEY UPDATE full_name = VALUES(full_name), password = VALUES(password), role = VALUES(role), account_status = VALUES(account_status), location = VALUES(location);

INSERT INTO Crop_Listings (seller_id, category_name, crop_name, quantity, unit_type, price_per_unit) VALUES
(2, 'Cereals', 'Maize', 100, 'kg', 500),
(2, 'Legumes', 'Beans', 80, 'kg', 900);

INSERT INTO Agri_Jobs (poster_id, service_type, description, budget, status) VALUES
(2, 'LABOR', 'Need workers for harvesting maize', 30000, 'OPEN'),
(3, 'TRANSPORT', 'Need transport for produce to Kigali market', 50000, 'OPEN');

INSERT INTO Gov_Supply_Requests (farmer_id, supply_type, details, quantity_needed, request_status) VALUES
(2, 'SEEDS', 'Need improved maize seeds', 10, 'SUBMITTED'),
(2, 'MANURE', 'Need organic manure for next season', 25, 'IN_REVIEW');

INSERT INTO Reports_and_Disputes (reporter_id, reported_user_id, reason, admin_action, status) VALUES
(3, 2, 'Late delivery complaint', 'NONE', 'OPEN');
