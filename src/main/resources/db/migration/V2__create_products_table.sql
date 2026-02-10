CREATE TABLE products (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INTEGER NOT NULL DEFAULT 0,
    sku VARCHAR(100) UNIQUE NOT NULL,
    category VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'AVAILABLE',
    average_rating DECIMAL(3, 2),
    total_reviews INTEGER DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE product_images (
    product_id UUID NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

CREATE INDEX idx_products_sku ON products(sku);
CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_products_status ON products(status);

INSERT INTO products (name, description, price, stock_quantity, sku, category, status)
VALUES
    ('Laptop HP Pavilion', 'High performance laptop with Intel i7', 1500.00, 10, 'LAPTOP-HP-001', 'ELECTRONICS', 'AVAILABLE'),
    ('Samsung Galaxy S24', 'Latest flagship smartphone', 999.00, 20, 'PHONE-SAM-001', 'ELECTRONICS', 'AVAILABLE'),
    ('Nike Air Max 90', 'Classic running shoes', 120.00, 50, 'SHOES-NIKE-001', 'FASHION', 'AVAILABLE'),
    ('Coffee Maker Deluxe', 'Automatic coffee machine', 89.99, 15, 'HOME-COFFEE-001', 'HOME', 'AVAILABLE'),
    ('Wireless Mouse', 'Ergonomic wireless mouse', 25.99, 100, 'COMP-MOUSE-001', 'ELECTRONICS', 'AVAILABLE');