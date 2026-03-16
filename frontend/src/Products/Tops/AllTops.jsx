import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Tops.css'; // or your common style

const AllTops = () => {
  const [allTops, setAllTops] = useState([]);

  useEffect(() => {
    const fetchData = async () => {
      try {
        const [casualRes, workRes, teeRes] = await Promise.all([
          axios.get('http://localhost:8080/api/tops'),
          axios.get('http://localhost:8080/api/worktops'),
          axios.get('http://localhost:8080/api/tees'),
        ]);
        setAllTops([...casualRes.data, ...workRes.data, ...teeRes.data]);
      } catch (error) {
        console.error('Error fetching all tops:', error);
      }
    };

    fetchData();
  }, []);

  const handleAddToCart = (top) => {
    console.log('Added to cart:', top);
    // You can connect this to your cart logic later
  };

  return (
    <div className="tops-grid">
      {allTops.length > 0 ? (
        allTops.map((top) => (
          <div className="tops-card" key={top.id}>
            <Link to={`/${top.category || 'tops'}/${top.id}`} className="tops-card">
              <img
                src={`http://localhost:3000${top.imageUrl}`}
                alt={top.name}
                className="tops-image"
              />
              <h3 className="tops-name">{top.name}</h3>
              <p className="tops-price">LKR {top.price.toFixed(2)}</p>
            </Link>
            <button
              className="bag-button"
              onClick={() => handleAddToCart(top)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No Tops Available</p>
      )}
    </div>
  );
};

export default AllTops;
