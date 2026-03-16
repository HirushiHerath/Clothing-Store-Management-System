import { useState } from "react";
import { Link } from "react-router-dom";
import './Navbar.css';

const Navbar = () => {
  const [openCategory, setOpenCategory] = useState(null);

  // Categories & Subcategories Data
  const categories = {
    TOPS: ["All Tops", "Casual Wear", "Work Wear", "Tees"],
    BOTTOMS: ["All Bottoms", "Casual Pants", "Workwear Pants", "Shorts", "Skirts"],
    DRESSES: ["All Dresses", "Casual Wear", "Work Wear"],
    NEW_ARRIVAL: [],
    SALE: [],
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <ul className="navbar-list">
          {Object.keys(categories).map((category) => (
            <li
              key={category}
              className="navbar-item"
              onMouseEnter={() => setOpenCategory(category)}
              onMouseLeave={() => setTimeout(() => setOpenCategory(null), 300)}
            >
              {/* For NEW_ARRIVAL and SALE */}
              {category === "NEW_ARRIVAL" ? (
                <Link to="/new-arrivals" className="navbar-button">
                  NEW ARRIVAL
                </Link>
              ) : category === "SALE" ? (
                <Link to="/sale" className="navbar-button">
                  SALE
                </Link>
              ) : (
                <>
                  <button className="navbar-button">{category}</button>

                  {openCategory === category && (
                    <div
                      className="navbar-dropdown"
                      onMouseEnter={() => setOpenCategory(category)}
                      onMouseLeave={() => setTimeout(() => setOpenCategory(null), 300)}
                    >
                      {categories[category].map((sub) => (
                        <Link
                          key={sub}
                          to={
                            category === "TOPS" && sub === "All Tops"
                              ? "/alltops"
                              : category === "TOPS" && sub === "Casual Wear"
                              ? "/tops"
                              : category === "TOPS" && sub === "Work Wear"
                              ? "/worktops"
                              : category === "TOPS" && sub === "Tees"
                              ? "/tees"
                              : category === "BOTTOMS" && sub === "All Bottoms"
                              ? "/allBottoms"
                              : category === "BOTTOMS" && sub === "Casual Pants"
                              ? "/casualPants"
                              : category === "BOTTOMS" && sub === "Workwear Pants"
                              ? "/workwearPants"
                              : category === "BOTTOMS" && sub === "Shorts"
                              ? "/shorts"
                              : category === "BOTTOMS" && sub === "Skirts"
                              ? "/skirts"
                              : category === "DRESSES" && sub === "All Dresses"
                              ? "/alldresses"
                              : category === "DRESSES" && sub === "Casual Wear"
                              ? "/casualdress"
                              : category === "DRESSES" && sub === "Work Wear"
                              ? "/workweardress"
                              : "#"
                          }
                          className="navbar-link"
                        >
                          {sub}
                        </Link>
                      ))}
                    </div>
                  )}
                </>
              )}
            </li>
          ))}
        </ul>
      </div>
    </nav>
  );
};

export default Navbar;
