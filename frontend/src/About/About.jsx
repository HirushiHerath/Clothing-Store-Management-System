import React from "react";
import image8 from "../Assets/logo.png";  // Import the image

export default function About() {
  return (
    <div className="bg-gray-100 min-h-screen py-12 px-6">
      {/* Title Section */}
      <h2 className="text-5xl font-bold text-blue-900 mb-6 text-center uppercase">
        About Us
      </h2>

      {/* Main Content */}
      <div className="bg-white shadow-lg rounded-lg p-10 mx-auto max-w-7xl">
        {/* Image & Text Section */}
        <div className="flex flex-col md:flex-row items-center">
          {/* Left - Image */}
          <div className="w-full md:w-1/2">
            <img 
              src={image8}  // Use the imported image here
              alt="Fashion Store"
              className="rounded-lg shadow-md w-full"
            />
          </div>

          {/* Right - Description */}
          <div className="w-full md:w-1/2 md:pl-10 mt-6 md:mt-0">
            <p className="text-lg text-gray-700 leading-relaxed">
              Welcome to <span className="font-bold text-blue-800">Amandi Fashion</span> — your one-stop destination for 
              trendy, elegant, and high-quality fashion wear.  
              <br /><br />
              Our passion for fashion drives us to bring you the latest trends while maintaining affordable luxury and premium quality.
            </p>
          </div>
        </div>

        <div className="mt-10 text-center">
          <h3 className="text-3xl font-semibold text-blue-800">Our Mission</h3>
          <p className="text-lg text-gray-600 mt-4">
            "To empower individuals with confidence and style by providing 
            the best fashion at affordable prices."
          </p>
        </div>

        {/* Our Team Section */}
        <div className="mt-12">
          <h3 className="text-3xl font-semibold text-blue-800 text-center">
            Meet Our Team
          </h3>

          {/* Team Members */}
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mt-6">
            {/* Team Member 1 */}
            <div className="bg-gray-50 shadow-md rounded-lg p-6 text-center">
              <img 
                src="https://source.unsplash.com/150x150/?person,man" 
                alt="Team Member"
                className="mx-auto rounded-full mb-4"
              />
              <h4 className="text-xl font-semibold text-gray-800">John Doe</h4>
              <p className="text-gray-600">Founder & CEO</p>
            </div>

            {/* Team Member 2 */}
            <div className="bg-gray-50 shadow-md rounded-lg p-6 text-center">
              <img 
                src="https://source.unsplash.com/150x150/?person,woman" 
                alt="Team Member"
                className="mx-auto rounded-full mb-4"
              />
              <h4 className="text-xl font-semibold text-gray-800">Sarah Smith</h4>
              <p className="text-gray-600">Creative Director</p>
            </div>

            {/* Team Member 3 */}
            <div className="bg-gray-50 shadow-md rounded-lg p-6 text-center">
              <img 
                src="https://source.unsplash.com/150x150/?person,model" 
                alt="Team Member"
                className="mx-auto rounded-full mb-4"
              />
              <h4 className="text-xl font-semibold text-gray-800">David Brown</h4>
              <p className="text-gray-600">Marketing Head</p>
            </div>
          </div>
        </div>

        {/* Call to Action */}
        <div className="mt-12 text-center">
          <h3 className="text-2xl font-bold text-blue-800">Join Our Journey</h3>
          <p className="text-lg text-gray-600 mt-2">
            Follow us on our social media and stay updated on the latest collections.
          </p>
          <div className="mt-4 flex justify-center space-x-4">
            <a href="#" className="text-blue-600 text-2xl hover:text-blue-400">
              🔵 Facebook
            </a>
            <a href="#" className="text-pink-500 text-2xl hover:text-pink-300">
              📸 Instagram
            </a>
            <a href="#" className="text-blue-400 text-2xl hover:text-blue-200">
              🐦 Twitter
            </a>
          </div>
        </div>
      </div>
    </div>
  );
}
