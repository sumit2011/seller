-- Create stores table
CREATE TABLE stores (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    seller_id UUID NOT NULL REFERENCES sellers(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL UNIQUE,
    description TEXT,
    logo_url VARCHAR(500),
    banner_url VARCHAR(500),
    theme_color VARCHAR(7) DEFAULT '#3B82F6',
    custom_domain VARCHAR(255),
    is_active BOOLEAN DEFAULT true,
    is_public BOOLEAN DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create index on seller_id for faster lookups
CREATE INDEX idx_stores_seller_id ON stores(seller_id);

-- Create index on slug for faster lookups
CREATE INDEX idx_stores_slug ON stores(slug);

-- Create index on name for search
CREATE INDEX idx_stores_name ON stores(name);

-- Create index on is_active for filtering
CREATE INDEX idx_stores_is_active ON stores(is_active);

-- Create index on is_public for filtering
CREATE INDEX idx_stores_is_public ON stores(is_public);

-- Create unique constraint on seller_id (one store per seller)
CREATE UNIQUE INDEX idx_stores_seller_id_unique ON stores(seller_id);

-- Create trigger to update updated_at timestamp
CREATE TRIGGER update_stores_updated_at BEFORE UPDATE ON stores
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
