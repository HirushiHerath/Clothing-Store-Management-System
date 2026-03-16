// src/Home/Home.jsx
import React, { useState, useEffect } from "react";
import image1 from "../Assets/beautiful-second-hand-market.jpg";  // Import image 1
import image2 from "../Assets/empty-boutique-shopping-centre.jpg";  // Import image 2
import './Home.css';  // Import the CSS file

const Home = () => {
  // State to control which image to display
  const [currentImage, setCurrentImage] = useState(image1);

  // Array of images for the background slider
  const images = [image1, image2];

  // State for custom opacity (default 0.5)
  const [opacity, setOpacity] = useState(8);

  // Use useEffect to change the background every 4 seconds
  useEffect(() => {
    const interval = setInterval(() => {
      setCurrentImage((prevImage) =>
        prevImage === image1 ? image2 : image1
      );
    }, 4000); // Change image every 4 seconds

    // Clean up the interval on component unmount
    return () => clearInterval(interval);
  }, []);

  return (
    <div
      className="home-container"
      style={{
        backgroundImage: `url(${currentImage})`, // Set background image dynamically
        opacity: opacity, // Apply custom opacity
      }}
    >
      <h1 className="home-title">Welcome to Amandi Fashion</h1>
      <p className="home-subtitle">Explore the latest trends and styles just for you</p>

      

      <div className="home-button-container">
        <button className="home-button">Get Started</button>
      </div>
    </div>
  );
};

export default Home;
