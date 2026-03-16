import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Dresss.css'; // Same CSS can be reused

const WorkwearDress = () => {
  const [dresses, setDresses] = useState([]);

  useEffect(() => {
    axios.get('http://localhost:8080/api/workweardresses') // Assuming the API endpoint for workwear dresses
      .then((res) => {
        console.log('Fetched Workwear Dresses:', res.data); 
        res.data.forEach(dress => {
          console.log('Image URL:', dress.imageUrl);
        });
        setDresses(res.data);
      })
      .catch((err) => {
        console.error('Error fetching workwear dresses:', err);
      });
  }, []);

  const handleAddToCart = (dress) => {
    console.log('Added to cart:', dress);
  };

  return (
    <div className="dress-grid">
      {dresses.length > 0 ? (
        dresses.map((dress) => (
          <div className="dress-card" key={dress.id}>
            <Link to={`/workweardresses/${dress.id}`} className="dress-card">
              <img
                src={dress.imageUrl}
                alt={dress.name}
                className="dress-image"
              />
              <h3 className="dress-name">{dress.name}</h3>
              <p className="dress-price">LKR {dress.price.toFixed(2)}</p>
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
        <p>No workwear dresses available</p>
      )}
    </div>
  );
};

export default WorkwearDress;
