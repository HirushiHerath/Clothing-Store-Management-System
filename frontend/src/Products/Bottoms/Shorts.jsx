import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Bottoms.css'; // Reuse the same CSS

const Shorts = () => {
  const [shorts, setShorts] = useState([]);

  useEffect(() => {
    axios.get('http://localhost:8080/api/shorts') 
      .then((res) => {
        console.log('Fetched Shorts:', res.data);
        res.data.forEach(short => {
          console.log('Image URL:', short.imageUrl);
        });
        setShorts(res.data);
      })
      .catch((err) => {
        console.error('Error fetching shorts:', err);
      });
  }, []);

  const handleAddToCart = (short) => {
    console.log('Added to cart:', short);
  };

  return (
    <div className="pants-grid">
      {shorts.length > 0 ? (
        shorts.map((short) => (
          <div className="pants-card" key={short.id}>
            <Link to={`/shorts/${short.id}`} className="pants-card">
              <img
                src={short.imageUrl}
                alt={short.name}
                className="pants-image"
              />
              <h3 className="pants-name">{short.name}</h3>
              <p className="pants-price">LKR {short.price.toFixed(2)}</p>
            </Link>

            <button
              className="bag-button"
              onClick={() => handleAddToCart(short)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No shorts available</p>
      )}
    </div>
  );
};

export default Shorts;
