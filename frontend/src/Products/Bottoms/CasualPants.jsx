import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Bottoms.css'; // Make sure you have this CSS file

const CasualPants = () => {
  const [pants, setPants] = useState([]);

  useEffect(() => {
    axios.get('http://localhost:8080/api/casualpants') // Adjust API path as needed
      .then((res) => {
        console.log('Fetched Casual Pants:', res.data); 
        res.data.forEach(pant => {
          console.log('Image URL:', pant.imageUrl);
        });
        setPants(res.data);
      })
      .catch((err) => {
        console.error('Error fetching casual pants:', err);
      });
  }, []);

  const handleAddToCart = (pant) => {
    console.log('Added to cart:', pant);
  };

  return (
    <div className="pants-grid">
      {pants.length > 0 ? (
        pants.map((pant) => (
          <div className="pants-card" key={pant.id}>
            <Link to={`/casualpants/${pant.id}`} className="pants-card">
              <img
                src={pant.imageUrl}
                alt={pant.name}
                className="pants-image"
              />
              <h3 className="pants-name">{pant.name}</h3>
              <p className="pants-price">LKR {pant.price.toFixed(2)}</p>
            </Link>

            <button
              className="bag-button"
              onClick={() => handleAddToCart(pant)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No casual pants available</p>
      )}
    </div>
  );
};

export default CasualPants;
