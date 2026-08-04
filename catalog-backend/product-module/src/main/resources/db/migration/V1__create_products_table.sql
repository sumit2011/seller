-- Create products table
CREATE TABLE products (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    store_id UUID NOT NULL REFERENCES stores(id) ON DELETE CASCADE,
    category_id UUID REFERENCES categories(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL,
    description TEXT,
    sku VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    compare_at_price DECIMAL(10, 2),
    cost_price DECIMAL(10, 2),
    quantity INTEGER DEFAULT 0,
    weight DECIMAL(10, 2),
    length DECIMAL(10, 2),
    width DECIMAL(10, 2),
    height DECIMAL(10, 2),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    is_featured BOOLEAN DEFAULT false,
    is_digital BOOLEAN DEFAULT false,
    download_url VARCHAR(500),
    requires_shipping BOOLEAN DEFAULT true,
    tax_class VARCHAR(50),
    meta_title VARCHAR(255),
    meta_description TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_product_slug UNIQUE (store_id, slug),
    CONSTRAINT unique_product_sku UNIQUE (store_id, sku)
);

-- Create index on store_id for faster lookups
CREATE INDEX idx_products_store_id ON products(store_id);

-- Create index on category_id for filtering
CREATE INDEX idx_products_category_id ON products(category_id);

-- Create index on slug for faster lookups
CREATE INDEX idx_products_slug ON products(slug);

-- Create index on sku for faster lookups
CREATE INDEX idx_products_sku ON products(sku);

-- Create index on status for filtering
CREATE INDEX idx_products_status ON products(status);

-- Create index on is_featured for filtering
CREATE INDEX idx_products_is_featured ON products(is_featured);

-- Create index on price for sorting
CREATE INDEX idx_products_price ON products(price);

-- Create index on created_at for sorting
CREATE INDEX idx_products_created_at ON products(created_at);

-- Create trigger to update updated_at timestamp
CREATE TRIGGER update_products_updated_at BEFORE UPDATE ON products
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
