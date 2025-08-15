-- Customer Table Creation Script
-- Following naming convention: names prefixed with 'nm', IDs prefixed with 'id'

CREATE TABLE tbl_user (
    id_user SERIAL primary key,
    nm_first VARCHAR(50) NOT NULL,
    nm_last VARCHAR(50) NOT NULL ,
    id_email VARCHAR(100) NOT NULL,
    nb_phone VARCHAR(15) NOT NULL,
    tx_password VARCHAR(50) NOT NULL,
    nm_user_type VARCHAR(50)  ,
    nm_role VARCHAR(50),
    ad_work VARCHAR(255),
    ad_home VARCHAR(255),
    ad_other VARCHAR(255),
    id_tenant INT,
    nb_recent_otp VARCHAR(6),
    dt_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dt_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fl_active BOOLEAN DEFAULT TRUE
);

-- Create indexes for better performance
CREATE INDEX idx_customer_email ON tbl_user(id_email);
CREATE INDEX idx_customer_phone ON tbl_user(nb_phone);
CREATE INDEX idx_customer_name ON tbl_user(nm_last, nm_first);

-- Add comments to table
ALTER TABLE customer COMMENT = 'Customer information table storing personal details and contact information';

-- Sample data insertion (optional)
-- INSERT INTO customer (nm_first, nm_last, id_email, nb_phone, tx_password, nb_recent_otp) 
-- VALUES 
--     ('John', 'Doe', 'john.doe@example.com', '1234567890', 'encrypted_password_123', '123456'),
--     ('Jane', 'Smith', 'jane.smith@example.com', '0987654321', 'encrypted_password_456', '654321');


-- Product Category Table Creation Script
CREATE TABLE tbl_product_category (
    id_prodcut_category SERIAL PRIMARY KEY,
    tx_category_name VARCHAR(100) NOT NULL,
    tx_slug VARCHAR(120) NOT NULL,
    tx_description VARCHAR(1000),
    tx_long_description VARCHAR(4000),
    tx_image_url VARCHAR(255),
    tx_thumbnail_url VARCHAR(255),
    fl_active BOOLEAN DEFAULT TRUE,
    id_user_created BIGINT,
    dt_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_user_updated BIGINT,
    dt_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_tenant INT
);

-- Optional indexes for product category
CREATE INDEX idx_product_category_slug ON tbl_product_category(tx_slug);

-- Product Table Creation Script
CREATE TABLE tbl_product (
    id_product SERIAL PRIMARY KEY,
    id_product_category BIGINT,
    nm_product VARCHAR(150) NOT NULL,
    tx_slug VARCHAR(120) NOT NULL,
    tx_description VARCHAR(1000),
    tx_long_description VARCHAR(4000),
    tx_image_url VARCHAR(255),
    tx_thumbnail_url VARCHAR(255),
    nb_max_price NUMERIC(10,2),
    nb_discount NUMERIC(10,2),
    nb_selling_price NUMERIC(10,2),
    fl_active BOOLEAN DEFAULT TRUE,
    id_user_created BIGINT,
    dt_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_user_updated BIGINT,
    dt_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_tenant INT
);

CREATE INDEX idx_product_slug ON tbl_product(tx_slug);
