import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Tops.css';  // You can rename this to WorkTees.css if you want to separate styling

const Tees = () => {
  const [tees, setTees] = useState([]);

  // Fetch Tees from backend
  useEffect(() => {
    axios.get('http://localhost:8080/api/tees') // Make sure backend path is correct
      .then((res) => {
        console.log('Fetched Tees:', res.data);
        res.data.forEach(tee => {
          console.log('Image URL:', tee.imageUrl);
        });
        setTees(res.data);
      })
      .catch((err) => {
        console.error('Error fetching Tees:', err);
      });
  }, []);

  const handleAddToCart = (tee) => {
    console.log('Added to cart:', tee);
    // Add cart logic here
  };

  return (
    <div className="tops-grid">
      {tees.length > 0 ? (
        tees.map((tee) => (
          <div className="tops-card" key={tee.id}>
            <Link to={`/tees/${tee.id}`} className="tops-card">
              <img
                src={`http://localhost:3000${tee.imageUrl}`}
                alt={tee.name}
                className="tops-image"
              />
              
              <h3 className="tops-name">{tee.name}</h3>
              <p className="tops-price">LKR {tee.price.toFixed(2)}</p>
            </Link>

            <button
              className="bag-button"
              onClick={() => handleAddToCart(tee)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No Tees available</p>
      )}
    </div>
  );
};

export default Tees;
