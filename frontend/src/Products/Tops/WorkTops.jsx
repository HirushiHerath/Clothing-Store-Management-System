import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Tops.css'; // You can rename this to WorkTops.css if you want to separate styling

const WorkTops = () => {
  const [workTops, setWorkTops] = useState([]);

  // Fetch WorkTops from backend
  useEffect(() => {
    axios.get('http://localhost:8080/api/worktops') // Make sure backend path is correct
      .then((res) => {
        console.log('Fetched WorkTops:', res.data);
        res.data.forEach(workTop => {
          console.log('Image URL:', workTop.imageUrl);
        });
        setWorkTops(res.data);
      })
      .catch((err) => {
        console.error('Error fetching WorkTops:', err);
      });
  }, []);

  const handleAddToCart = (workTop) => {
    console.log('Added to cart:', workTop);
    // Add cart logic here
  };

  return (
    <div className="tops-grid">
      {workTops.length > 0 ? (
        workTops.map((workTop) => (
          <div className="tops-card" key={workTop.id}>
            <Link to={`/worktops/${workTop.id}`} className="tops-card">
            <img
                 src={`http://localhost:3000${workTop.imageUrl}`}  // Prefix with the correct base URL
                 alt={workTop.name}
                 className="tops-image"
                 />

              <h3 className="tops-name">{workTop.name}</h3>
              <p className="tops-price">LKR {workTop.price.toFixed(2)}</p>
            </Link>

            <button
              className="bag-button"
              onClick={() => handleAddToCart(workTop)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No WorkTops available</p>
      )}
    </div>
  );
};

export default WorkTops;
