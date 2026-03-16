// Header.jsx
import React from "react";
import { Link } from "react-router-dom"; // ✅ Import Link
import './Header.css'; // Import the external CSS file

export default function Header() {
  return (
    <header className="header">
      <div className="container">
        
        {/* Left Side: Brand Name */}
        <h1 className="brand-name">
          Amandi Fashion
        </h1>

        {/* Right Side: Navigation Links */}
        <nav className="nav-links">
          <Link to="/" className="nav-link">
            Home
          </Link>
          <Link to="/" className="nav-link">
            Item
          </Link>
          <Link to="/contact" className="nav-link">
            Contact Us
          </Link>
          <Link to="/about" className="nav-link">
            About
          </Link>
        </nav>
      </div>

      <div className="auth-buttons">
        <Link to="/signup" className="signup-link">Sign Up</Link>
        <Link to="/login" className="login-link">Login</Link> {/* Ensure this link is correct */}
      </div>

      {/* Mobile Links (shown on small screens) */}
      <div className="mobile-nav">
        <nav className="mobile-nav-links">
          <Link to="/" className="mobile-nav-link">
            Home
          </Link>
          <Link to="/" className="mobile-nav-link">
            Items
          </Link>
          <Link to="/contact" className="mobile-nav-link">
            Contact Us
          </Link>
          <Link to="/about" className="mobile-nav-link">
            About
          </Link>
        </nav>
      </div>
    </header>
  );
}
