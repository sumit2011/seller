import Link from "next/link"

export function Header() {
  return (
    <header className="bg-white shadow-sm border-b">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between h-16">
          <div className="flex items-center">
            <Link href="/" className="text-xl font-bold text-indigo-600">
              Catalog
            </Link>
          </div>
          <nav className="flex items-center gap-4">
            <Link href="/(auth)/login" className="text-gray-600 hover:text-gray-900">
              Login
            </Link>
            <Link href="/(auth)/register" className="px-4 py-2 bg-indigo-600 text-white rounded-lg hover:bg-indigo-700">
              Register
            </Link>
          </nav>
        </div>
      </div>
    </header>
  )
}
