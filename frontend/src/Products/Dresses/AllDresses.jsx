import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Dresss.css'; // Reuse the same style or create Dresses.css if needed

const AllDresses = () => {
  const [allDresses, setAllDresses] = useState([]);

  useEffect(() => {
    const fetchData = async () => {
      try {
        const [casualRes, workwearRes] = await Promise.all([
          axios.get('http://localhost:8080/api/casualdresses'),
          axios.get('http://localhost:8080/api/workweardresses'),
        ]);
        setAllDresses([...casualRes.data, ...workwearRes.data]);
      } catch (error) {
        console.error('Error fetching all dresses:', error);
      }
    };

    fetchData();
  }, []);

  const handleAddToCart = (dress) => {
    console.log('Added to cart:', dress);
    // You can implement your cart logic here
  };

  return (
    <div className="tops-grid">
      {allDresses.length > 0 ? (
        allDresses.map((dress) => (
          <div className="tops-card" key={dress.id}>
            <Link to={`/${dress.category || 'dresses'}/${dress.id}`} className="tops-card">
              <img
                src={`http://localhost:3000${dress.imageUrl}`}
                alt={dress.name}
                className="tops-image"
              />
              <h3 className="tops-name">{dress.name}</h3>
              <p className="tops-price">LKR {dress.price.toFixed(2)}</p>
            </Link>
            <button
              className="bag-button"
              onClick={() => handleAddToCart(dress)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No Dresses Available</p>
      )}
    </div>
  );
};

export default AllDresses;
