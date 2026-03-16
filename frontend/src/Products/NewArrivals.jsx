import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './NewArrival.css'; // Reuse Bottoms.css or rename to something general like Items.css

const NewArrivals = () => {
  const [items, setItems] = useState([]);

  useEffect(() => {
    axios.get('http://localhost:8080/api/new-arrivals')
      .then(res => {
        console.log('Fetched New Arrivals:', res.data);
        res.data.forEach(item => {
          console.log('Image URL:', item.image);
        });
        setItems(res.data);
      })
      .catch(err => {
        console.error('Error fetching new arrivals:', err);
      });
  }, []);

  const handleAddToCart = (item) => {
    console.log('Added to cart:', item);
  };

  return (
    <div className="item-grid"> {/* You can rename this class in CSS if needed */}
      {items.length > 0 ? (
        items.map((item) => (
          <div className="item-card" key={item.id}>
            <Link to={`/newarrivals/${item.id}`} className="item-card">
<img 
src={`${process.env.PUBLIC_URL}${item.imageUrl}`} 
alt={item.name}
className="item-image"
/>
              <h3 className="item-name">{item.name}</h3>
              <p className="item-price">LKR {item.price.toFixed(2)}</p>
            </Link>

            <button
              className="bag-button"
              onClick={() => handleAddToCart(item)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No new arrivals available</p>
      )}
    </div>
  );
};

export default NewArrivals;
