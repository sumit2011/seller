-- Create categories table
CREATE TABLE categories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    store_id UUID NOT NULL REFERENCES stores(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL,
    description TEXT,
    parent_id UUID REFERENCES categories(id) ON DELETE SET NULL,
    image_url VARCHAR(500),
    display_order INTEGER DEFAULT 0,
    is_active BOOLEAN DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_category_slug UNIQUE (store_id, slug)
);

-- Create index on store_id for faster lookups
CREATE INDEX idx_categories_store_id ON categories(store_id);

-- Create index on slug for faster lookups
CREATE INDEX idx_categories_slug ON categories(slug);

-- Create index on parent_id for hierarchical queries
CREATE INDEX idx_categories_parent_id ON categories(parent_id);

-- Create index on is_active for filtering
CREATE INDEX idx_categories_is_active ON categories(is_active);

-- Create index on display_order for sorting
CREATE INDEX idx_categories_display_order ON categories(display_order);

-- Create trigger to update updated_at timestamp
CREATE TRIGGER update_categories_updated_at BEFORE UPDATE ON categories
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
