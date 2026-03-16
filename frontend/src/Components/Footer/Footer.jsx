import React from "react";
import './Footer.css'; // Import the external CSS file

const Footer = () => {
  return (
    <footer className="footer">
      <div className="footer-container">
        
        {/* Shop Section */}
        <div className="footer-section">
          <h3 className="footer-heading">SHOP</h3>
          <ul className="footer-list">
            <li>Women</li>
            <li>Men</li>
            <li>Kids</li>
            <li>Mother & Baby</li>
            <li>Home & Lifestyle</li>
            <li>Health & Beauty</li>
            <li>Avurudu</li>
            <li>Sale</li>
          </ul>
        </div>

        {/* Information Section */}
        <div className="footer-section">
          <h3 className="footer-heading">INFORMATION</h3>
          <ul className="footer-list">
            <li>Shipping Policy</li>
            <li>Returns & Exchanges</li>
            <li>Terms & Conditions</li>
            <li>Privacy Policy</li>
          </ul>
        </div>

        {/* Company Section */}
        <div className="footer-section">
          <h3 className="footer-heading">COMPANY</h3>
          <ul className="footer-list">
            <li>About Us</li>
            <li>Contact Us</li>
            <li>FAQs</li>
            <li>CSR</li>
            <li>Our Branches</li>
          </ul>
        </div>

        {/* Newsletter Signup */}
        <div className="footer-section">
          <h3 className="footer-heading">NEWSLETTER SIGN UP</h3>
          <p className="footer-text">
            Sign up for exclusive updates, new arrivals & insider-only discounts
          </p>
          <div className="footer-signup">
            <input
              type="email"
              placeholder="Enter your email address"
              className="footer-input"
            />
            <button className="footer-submit-button">
              SUBMIT
            </button>
          </div>

          {/* Social Media Icons */}
          <div className="footer-social-icons">
            <div className="footer-social-icon">
              <FaFacebookF />
            </div>
            <div className="footer-social-icon">
              <FaInstagram />
            </div>
            <div className="footer-social-icon">
              <FaTiktok />
            </div>
            <div className="footer-social-icon">
              <FaYoutube />
            </div>
          </div>
        </div>

      </div>
    </footer>
  );
};

export default Footer;
