import { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { FiShoppingBag } from 'react-icons/fi';
import './Bottoms.css'; 

const AllBottoms = () => {
  const [allBottoms, setAllBottoms] = useState([]);

  useEffect(() => {
    const fetchData = async () => {
      try {
        const [casualRes, workRes, shortsRes] = await Promise.all([
          axios.get('http://localhost:8080/api/casualpants'),
          axios.get('http://localhost:8080/api/workwearpants'),
          axios.get('http://localhost:8080/api/shorts'),
        ]);
        setAllBottoms([...casualRes.data, ...workRes.data, ...shortsRes.data]);
      } catch (error) {
        console.error('Error fetching all bottoms:', error);
      }
    };

    fetchData();
  }, []);


  
  const handleAddToCart = (bottom) => {
    console.log('Added to cart:', bottom);
    // Add cart logic here if needed
  };

  return (
    <div className="pants-grid">
      {allBottoms.length > 0 ? (
        allBottoms.map((bottom) => (
          <div className="pants-card" key={bottom.id}>
            <Link to={`/${bottom.category || 'bottoms'}/${bottom.id}`} className="pants-card">
              <img
                src={`http://localhost:3000${bottom.imageUrl}`}
                alt={bottom.name}
                className="pants-image"
              />
              <h3 className="pants-name">{bottom.name}</h3>
              <p className="pants-price">LKR {bottom.price.toFixed(2)}</p>
            </Link>
          <button
              className="bag-button"
              onClick={() => handleAddToCart(bottom)}
              aria-label="Add to cart"
            >
              <FiShoppingBag className="bag-icon" />
            </button>
          </div>
        ))
      ) : (
        <p>No Bottoms Available</p>
      )}
    </div>
  );
};
export default AllBottoms;
