# Frontend Project Structure

## Directory Layout

```
apps/web/
├── package.json
├── tsconfig.json
├── next.config.js
├── tailwind.config.ts
├── postcss.config.js
├── .eslintrc.json
├── .env.local.example
├── .gitignore
├── README.md
│
└── src/
    ├── app/                          # Next.js App Router
    │   ├── layout.tsx               # Root layout
    │   ├── page.tsx                 # Home page
    │   ├── globals.css              # Global styles
    │   ├── (auth)/                  # Auth group
    │   │   ├── login/
    │   │   │   └── page.tsx
    │   │   └── register/
    │   │       └── page.tsx
    │   ├── (dashboard)/             # Dashboard group
    │   │   ├── layout.tsx           # Dashboard layout
    │   │   ├── page.tsx             # Dashboard home
    │   │   ├── products/
    │   │   │   ├── page.tsx         # Products list
    │   │   │   └── [id]/
    │   │   │       └── page.tsx     # Product detail
    │   │   ├── categories/
    │   │   │   └── page.tsx         # Categories list
    │   │   ├── orders/
    │   │   │   ├── page.tsx         # Orders list
    │   │   │   └── [id]/
    │   │   │       └── page.tsx     # Order detail
    │   │   ├── analytics/
    │   │   │   └── page.tsx         # Analytics page
    │   │   └── settings/
    │   │       └── page.tsx         # Settings page
    │   └── store/                   # Public store
    │       └── [slug]/
    │           └── page.tsx         # Public catalogue
    │
    ├── components/                   # Shared components
    │   ├── ui/                      # shadcn/ui components
    │   │   ├── button.tsx
    │   │   ├── input.tsx
    │   │   ├── label.tsx
    │   │   ├── card.tsx
    │   │   ├── dialog.tsx
    │   │   ├── dropdown-menu.tsx
    │   │   ├── select.tsx
    │   │   ├── tabs.tsx
    │   │   ├── toast.tsx
    │   │   ├── separator.tsx
    │   │   └── ...
    │   ├── layout/                  # Layout components
    │   │   ├── Header.tsx
    │   │   ├── Footer.tsx
    │   │   ├── Sidebar.tsx
    │   │   └── DashboardLayout.tsx
    │   ├── common/                  # Common components
    │   │   ├── LoadingSpinner.tsx
    │   │   ├── ErrorBoundary.tsx
    │   │   ├── EmptyState.tsx
    │   │   └── PageHeader.tsx
    │   └── features/                # Feature-specific components
    │       ├── auth/
    │       │   ├── LoginForm.tsx
    │       │   └── RegisterForm.tsx
    │       ├── products/
    │       │   ├── ProductCard.tsx
    │       │   ├── ProductForm.tsx
    │       │   ├── ProductList.tsx
    │       │   └── ProductImageUpload.tsx
    │       ├── categories/
    │       │   ├── CategoryCard.tsx
    │       │   ├── CategoryForm.tsx
    │       │   └── CategoryList.tsx
    │       ├── orders/
    │       │   ├── OrderCard.tsx
    │       │   ├── OrderDetail.tsx
    │       │   └── OrderStatusBadge.tsx
    │       ├── analytics/
    │       │   ├── StatsCard.tsx
    │       │   ├── RevenueChart.tsx
    │       │   └── TopProductsTable.tsx
    │       └── catalog/
    │           ├── PublicProductCard.tsx
    │           ├── CartDrawer.tsx
    │           └── CheckoutForm.tsx
    │
    ├── hooks/                        # Custom React hooks
    │   ├── useAuth.ts
    │   ├── useProducts.ts
    │   ├── useCategories.ts
    │   ├── useOrders.ts
    │   ├── useAnalytics.ts
    │   ├── useCart.ts
    │   └── useDebounce.ts
    │
    ├── providers/                    # Context providers
    │   ├── QueryProvider.tsx
    │   ├── ThemeProvider.tsx
    │   ├── ToastProvider.tsx
    │   └── AuthProvider.tsx
    │
    ├── services/                     # API services
    │   ├── api.ts                    # Axios instance
    │   ├── auth.service.ts
    │   ├── product.service.ts
    │   ├── category.service.ts
    │   ├── order.service.ts
    │   ├── analytics.service.ts
    │   └── storage.service.ts
    │
    ├── store/                        # Zustand stores
    │   ├── auth.store.ts
    │   ├── cart.store.ts
    │   └── ui.store.ts
    │
    ├── types/                        # TypeScript types
    │   ├── auth.types.ts
    │   ├── product.types.ts
    │   ├── category.types.ts
    │   ├── order.types.ts
    │   ├── analytics.types.ts
    │   └── common.types.ts
    │
    ├── utils/                        # Utility functions
    │   ├── cn.ts                     # Class name utility
    │   ├── format.ts                 # Formatting utilities
    │   ├── validation.ts             # Validation helpers
    │   └── constants.ts              # Constants
    │
    └── lib/                          # Third-party library configs
        └── utils.ts
```

## Feature-First Architecture

The frontend follows a feature-first architecture where components are organized by feature rather than by type. This makes it easier to:

- Locate all code related to a specific feature
- Maintain feature boundaries
- Scale features independently
- Onboard new developers

### Feature Structure Example

For the "products" feature:

```
src/
├── components/features/products/
│   ├── ProductCard.tsx          # Display component
│   ├── ProductForm.tsx          # Form component
│   ├── ProductList.tsx          # List component
│   └── ProductImageUpload.tsx   # Upload component
├── hooks/useProducts.ts         # Custom hook
├── services/product.service.ts   # API service
├── types/product.types.ts       # TypeScript types
└── app/(dashboard)/products/    # Pages
    ├── page.tsx
    └── [id]/page.tsx
```

## Key Architectural Decisions

### 1. App Router over Pages Router
- Next.js 15 App Router provides better performance
- Server Components by default
- Improved data fetching patterns
- Better TypeScript support

### 2. TanStack Query for Data Fetching
- Automatic caching and revalidation
- Optimistic updates
- Background refetching
- Loading and error states handled automatically

### 3. Zustand for State Management
- Lightweight and simple
- No Context Provider boilerplate
- Excellent TypeScript support
- Easy to test

### 4. React Hook Form + Zod
- Performant form handling
- Type-safe validation
- Great developer experience
- Minimal re-renders

### 5. shadcn/ui Components
- Beautiful, accessible components
- Copy-paste, not install
- Fully customizable
- Built on Radix UI primitives

### 6. Feature-First Organization
- Easier to locate feature code
- Better scalability
- Clear feature boundaries
- Easier to extract features later

## File Naming Conventions

- **Components**: PascalCase (e.g., `ProductCard.tsx`)
- **Hooks**: camelCase with `use` prefix (e.g., `useProducts.ts`)
- **Services**: camelCase with `.service` suffix (e.g., `product.service.ts`)
- **Types**: camelCase with `.types` suffix (e.g., `product.types.ts`)
- **Utilities**: camelCase (e.g., `format.ts`)
- **Pages**: `page.tsx` (Next.js convention)
- **Layouts**: `layout.tsx` (Next.js convention)

## Import Aliases

Configure `tsconfig.json` with path aliases:

```json
{
  "compilerOptions": {
    "paths": {
      "@/*": ["./src/*"],
      "@/components/*": ["./src/components/*"],
      "@/hooks/*": ["./src/hooks/*"],
      "@/services/*": ["./src/services/*"],
      "@/store/*": ["./src/store/*"],
      "@/types/*": ["./src/types/*"],
      "@/utils/*": ["./src/utils/*"],
      "@/lib/*": ["./src/lib/*"]
    }
  }
}
```

## Environment Variables

```env
NEXT_PUBLIC_API_URL=http://localhost:8080
```

## Component Hierarchy

```
App Layout
├── Providers (Query, Theme, Toast, Auth)
│   └── Root Layout
│       ├── Header
│       ├── Main Content
│       │   ├── Page Content
│       │   └── Feature Components
│       └── Footer
└── Toast Container
```

## Data Flow

```
User Interaction
    ↓
Component Event Handler
    ↓
Custom Hook (useX)
    ↓
Service (API Call)
    ↓
TanStack Query (Cache/State)
    ↓
Component Re-render
```

## Authentication Flow

```
Login Page
    ↓
AuthService.login()
    ↓
Store tokens in Zustand
    ↓
Axios interceptor adds headers
    ↓
Protected routes check auth state
```

## Error Handling Strategy

1. **Global Error Boundary**: Catches React errors
2. **TanStack Query Error Handling**: API errors
3. **Toast Notifications**: User-facing errors
4. **Form Validation**: Client-side validation
5. **API Error Responses**: Server-side validation

## Performance Optimizations

1. **Server Components**: Where possible
2. **Image Optimization**: Next.js Image component
3. **Code Splitting**: Automatic with App Router
4. **Lazy Loading**: For heavy components
5. **Memoization**: React.memo, useMemo, useCallback
6. **Virtual Scrolling**: For long lists

## Responsive Design

- Mobile-first approach
- Tailwind CSS breakpoints
- Responsive components
- Touch-friendly interactions

## Accessibility

- ARIA labels
- Keyboard navigation
- Screen reader support
- Focus management
- Color contrast compliance

## Testing Strategy (Future)

- Unit tests: Vitest
- Component tests: React Testing Library
- E2E tests: Playwright
- Visual regression: Chromatic

## Build Configuration

- **Development**: `npm run dev`
- **Production**: `npm run build && npm start`
- **Linting**: `npm run lint`
- **Type Checking**: `npm run type-check`
