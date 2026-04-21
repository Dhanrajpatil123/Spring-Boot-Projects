import React from 'react'
import {Link} from "react-router-dom"

function Navbar() {
  return (
    <>
      <marquee className = "font-bold text-red-700">Hello Everyone...! This is our simple Authentication System using Spring Boot, React Js and MySQL</marquee>
      <nav className="bg-gray-700 p-4 text-white flex justify-between">
          <h1 className="text-xl font-bold">Auth System</h1>

          <div className="space-x-4">
              <Link to="/" className="hover:font-bold hover:border p-2 rounded">Home</Link>
              <Link to= "/signin" className="hover:font-bold hover:border p-2 rounded">Sign In</Link>
              <Link to= "/signup" className="hover:font-bold hover:border p-2 rounded">Sign Up</Link> 
          </div>

      </nav>

    </>
  )
}

export default Navbar
