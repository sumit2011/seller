"use client"

import { useAuthStore } from "@/store/auth.store"
import Link from "next/link"

export default function DashboardPage() {
  const { user } = useAuthStore()

  return (
    <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-900">
          Welcome back, {user?.email || 'User'}
        </h1>
        <p className="text-gray-600 mt-2">
          Manage your products, categories, and orders from here
        </p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        <Link href="/dashboard/products">
          <div className="bg-white p-6 rounded-lg shadow-sm border hover:shadow-md transition cursor-pointer">
            <h3 className="text-lg font-semibold text-gray-900 mb-2">Products</h3>
            <p className="text-gray-600 mb-4">Manage your product catalog</p>
            <span className="text-indigo-600 hover:text-indigo-700 font-medium">
              Manage Products →
            </span>
          </div>
        </Link>

        <Link href="/dashboard/categories">
          <div className="bg-white p-6 rounded-lg shadow-sm border hover:shadow-md transition cursor-pointer">
            <h3 className="text-lg font-semibold text-gray-900 mb-2">Categories</h3>
            <p className="text-gray-600 mb-4">Organize your products</p>
            <span className="text-indigo-600 hover:text-indigo-700 font-medium">
              Manage Categories →
            </span>
          </div>
        </Link>

        <Link href="/dashboard/orders">
          <div className="bg-white p-6 rounded-lg shadow-sm border hover:shadow-md transition cursor-pointer">
            <h3 className="text-lg font-semibold text-gray-900 mb-2">Orders</h3>
            <p className="text-gray-600 mb-4">Track customer orders</p>
            <span className="text-indigo-600 hover:text-indigo-700 font-medium">
              View Orders →
            </span>
          </div>
        </Link>

        <Link href="/dashboard/analytics">
          <div className="bg-white p-6 rounded-lg shadow-sm border hover:shadow-md transition cursor-pointer">
            <h3 className="text-lg font-semibold text-gray-900 mb-2">Analytics</h3>
            <p className="text-gray-600 mb-4">View performance metrics</p>
            <span className="text-indigo-600 hover:text-indigo-700 font-medium">
              View Analytics →
            </span>
          </div>
        </Link>

        <Link href="/dashboard/settings">
          <div className="bg-white p-6 rounded-lg shadow-sm border hover:shadow-md transition cursor-pointer">
            <h3 className="text-lg font-semibold text-gray-900 mb-2">Settings</h3>
            <p className="text-gray-600 mb-4">Configure your account</p>
            <span className="text-indigo-600 hover:text-indigo-700 font-medium">
              Manage Settings →
            </span>
          </div>
        </Link>
      </div>
    </div>
  )
}
