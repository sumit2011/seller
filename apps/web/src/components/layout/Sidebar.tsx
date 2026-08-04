"use client"

import Link from "next/link"
import { usePathname } from "next/navigation"

const menuItems = [
  { name: "Dashboard", href: "/dashboard" },
  { name: "Products", href: "/dashboard/products" },
  { name: "Categories", href: "/dashboard/categories" },
  { name: "Orders", href: "/dashboard/orders" },
  { name: "Analytics", href: "/dashboard/analytics" },
  { name: "Settings", href: "/dashboard/settings" },
]

export function Sidebar() {
  const pathname = usePathname()

  return (
    <aside className="w-64 bg-white border-r h-screen fixed left-0 top-0">
      <div className="p-6">
        <Link href="/dashboard" className="text-xl font-bold text-indigo-600">
          Dashboard
        </Link>
      </div>
      <nav className="mt-6">
        {menuItems.map((item) => (
          <Link
            key={item.href}
            href={item.href}
            className={`block px-6 py-3 text-gray-600 hover:bg-gray-50 hover:text-gray-900 ${
              pathname === item.href ? "bg-indigo-50 text-indigo-600 border-r-4 border-indigo-600" : ""
            }`}
          >
            {item.name}
          </Link>
        ))}
      </nav>
    </aside>
  )
}
