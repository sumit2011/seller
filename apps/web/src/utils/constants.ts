/**
 * API endpoints
 */
export const API_ENDPOINTS = {
  AUTH: {
    REGISTER: '/api/v1/auth/register',
    LOGIN: '/api/v1/auth/login',
    REFRESH: '/api/v1/auth/refresh',
    LOGOUT: '/api/v1/auth/logout',
    ME: '/api/v1/auth/me',
  },
  STORE: {
    CREATE: '/api/v1/store',
    UPDATE: (id: string) => `/api/v1/store/${id}`,
    DELETE: (id: string) => `/api/v1/store/${id}`,
    GET_BY_ID: (id: string) => `/api/v1/store/${id}`,
    GET_BY_SLUG: (slug: string) => `/api/v1/store/slug/${slug}`,
  },
  CATEGORY: {
    CREATE: '/api/v1/category',
    LIST: '/api/v1/category',
    UPDATE: (id: string) => `/api/v1/category/${id}`,
    DELETE: (id: string) => `/api/v1/category/${id}`,
  },
  PRODUCT: {
    CREATE: '/api/v1/product',
    LIST: '/api/v1/product',
    GET_BY_ID: (id: string) => `/api/v1/product/${id}`,
    UPDATE: (id: string) => `/api/v1/product/${id}`,
    DELETE: (id: string) => `/api/v1/product/${id}`,
    SEARCH: '/api/v1/product/search',
  },
  ORDER: {
    CREATE: '/api/v1/order',
    LIST: '/api/v1/order',
    GET_BY_ID: (id: string) => `/api/v1/order/${id}`,
    UPDATE_STATUS: (id: string) => `/api/v1/order/${id}/status`,
  },
  ANALYTICS: {
    DASHBOARD: '/api/v1/analytics/dashboard',
    REVENUE: '/api/v1/analytics/revenue',
    VISITORS: '/api/v1/analytics/visitors',
    TOP_PRODUCTS: '/api/v1/analytics/top-products',
  },
  STORAGE: {
    UPLOAD: '/api/v1/storage/upload',
    DELETE: (id: string) => `/api/v1/storage/${id}`,
  },
} as const

/**
 * Order status constants
 */
export const ORDER_STATUS = {
  NEW: 'NEW',
  CONFIRMED: 'CONFIRMED',
  PACKED: 'PACKED',
  SHIPPED: 'SHIPPED',
  DELIVERED: 'DELIVERED',
  CANCELLED: 'CANCELLED',
} as const

/**
 * Product status constants
 */
export const PRODUCT_STATUS = {
  ACTIVE: 'ACTIVE',
  HIDDEN: 'HIDDEN',
  OUT_OF_STOCK: 'OUT_OF_STOCK',
} as const

/**
 * User roles
 */
export const USER_ROLES = {
  SELLER: 'SELLER',
  ADMIN: 'ADMIN',
} as const

/**
 * Pagination defaults
 */
export const PAGINATION = {
  DEFAULT_PAGE: 1,
  DEFAULT_PAGE_SIZE: 20,
  PAGE_SIZE_OPTIONS: [10, 20, 50, 100],
} as const

/**
 * Local storage keys
 */
export const STORAGE_KEYS = {
  ACCESS_TOKEN: 'access_token',
  REFRESH_TOKEN: 'refresh_token',
  USER_DATA: 'user_data',
  CART_ITEMS: 'cart_items',
  THEME: 'theme',
} as const
