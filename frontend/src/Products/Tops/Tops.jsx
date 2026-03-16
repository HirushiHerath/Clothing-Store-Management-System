import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Tops.css';

const Tops = () => {
  const [tops, setTops] = useState([]);

  // Fetch data from backend
  useEffect(() => {
    axios.get('http://localhost:8080/api/tops') // Spring Boot endpoint
      .then((res) => {
        console.log('Fetched Tops:', res.data); 
      
        res.data.forEach(top => {
          console.log('Image URL:', top.imageUrl); // <- 🔍 look here
        });
        setTops(res.data);
      })
      .catch((err) => {
        console.error('Error fetching tops:', err);
      });
  }, []);
  

  // Handle Add to Cart (basic console log version)
  const handleAddToCart = (top) => {
    console.log('Added to cart:', top);
    // You can integrate cart logic here (e.g., Redux, context, or localStorage)
  };

  return (
    <div className="tops-grid">
      {tops.length > 0 ? (
        tops.map((top) => (
          <div className="tops-card" key={top.id}>
            <Link to={`/tops/${top.id}`} className="tops-card">
              <img
                src={top.imageUrl} // Corrected image path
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
        <p>No tops available</p>  // Show a message if no data is available
      )}
    </div>
  );
};

export default Tops;
