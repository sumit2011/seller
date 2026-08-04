# Product Catalogue - Frontend

## Overview

This is the frontend application for the Product Catalogue SaaS Platform, built with Next.js 15, React, TypeScript, and Tailwind CSS.

## Tech Stack

- **Framework**: Next.js 15 (App Router)
- **Language**: TypeScript
- **Styling**: Tailwind CSS
- **Components**: shadcn/ui (Radix UI primitives)
- **State Management**: Zustand
- **Data Fetching**: TanStack Query
- **Forms**: React Hook Form + Zod
- **HTTP Client**: Axios
- **Icons**: Lucide React

## Getting Started

### Prerequisites

- Node.js 18+ 
- npm or yarn

### Installation

```bash
# Install dependencies
npm install

# Set up environment variables
cp .env.local.example .env.local

# Run development server
npm run dev
```

### Build for Production

```bash
npm run build
npm start
```

## Project Structure

```
src/
├── app/              # Next.js App Router pages
├── components/       # React components
├── hooks/            # Custom React hooks
├── providers/        # Context providers
├── services/         # API services
├── store/            # Zustand stores
├── types/            # TypeScript types
├── utils/            # Utility functions
└── lib/              # Library configurations
```

## Key Features

### Authentication
- User registration and login
- JWT token management
- Protected routes
- Token refresh mechanism

### Dashboard
- Product management
- Category management
- Order management
- Analytics dashboard

### Public Catalogue
- Browse products by store slug
- Search and filter products
- Add to cart
- Place orders

## State Management

### Auth Store
Manages authentication state using Zustand:
- User data
- Access/refresh tokens
- Authentication status

### Cart Store
Manages shopping cart:
- Cart items
- Quantities
- Total price

## API Integration

All API calls go through a centralized Axios instance with:
- Automatic token injection
- Token refresh on 401 errors
- Error handling
- Request/response interceptors

## Styling

Uses Tailwind CSS with shadcn/ui components:
- Dark mode support
- Responsive design
- Accessible components
- Customizable theme

## Environment Variables

```env
NEXT_PUBLIC_API_URL=http://localhost:8080
```

## Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm start` - Start production server
- `npm run lint` - Run ESLint
- `npm run type-check` - Run TypeScript type checking

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Performance

- Server Components where possible
- Image optimization with Next.js Image
- Code splitting
- Lazy loading
- TanStack Query caching
