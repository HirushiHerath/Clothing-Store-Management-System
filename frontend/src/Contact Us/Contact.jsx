import React from "react";
import { FaFacebookF, FaInstagram, FaTiktok, FaYoutube } from "react-icons/fa";

export default function Contact() {
  return (
    <div className="bg-gray-100 min-h-screen flex flex-col items-center py-12 px-6">
      <div className="w-full max-w-6xl flex flex-col md:flex-row bg-white shadow-lg rounded-lg p-8">
        
        {/* Left - Contact Form */}
        <div className="w-full md:w-2/3 p-4">
          <h2 className="text-3xl font-bold text-gray-900 mb-4 uppercase">Contact</h2>
          <p className="text-gray-600 mb-6">
            We love to hear from you about our customer service, website, or anything you’d like to share. Your comments and suggestions are appreciated.
          </p>

          <form className="space-y-4">
            <div>
              <label className="block text-gray-700 font-semibold mb-2">Name</label>
              <input type="text" placeholder="Enter your name" className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500" />
            </div>
            <div>
              <label className="block text-gray-700 font-semibold mb-2">Phone Number</label>
              <input type="tel" placeholder="Enter your phone number" className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500" />
            </div>
            <div>
              <label className="block text-gray-700 font-semibold mb-2">Email <span className="text-red-500">*</span></label>
              <input type="email" placeholder="Enter your email" className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500" />
            </div>
            <div>
              <label className="block text-gray-700 font-semibold mb-2">Comment <span className="text-red-500">*</span></label>
              <textarea rows="4" placeholder="Write your message..." className="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500"></textarea>
            </div>
            <div className="flex justify-start">
              <button className="bg-blue-700 text-white px-6 py-2 rounded-lg hover:bg-blue-800 transition duration-300">
                Submit Contact
              </button>
            </div>
          </form>
        </div>

        {/* Right - Help Section */}
        <div className="w-full md:w-1/3 bg-gray-100 p-6 rounded-lg shadow-md md:ml-6">
          <h3 className="text-xl font-bold text-gray-900 mb-4">Live Help</h3>
          <p className="text-gray-600 mb-4">
            If you have an issue or need immediate assistance, contact our customer service. If unavailable, drop us an email, and we'll get back to you within 20-36 hours.
          </p>
          <div className="space-y-3">
            <p className="flex items-center space-x-2">
              <span className="text-blue-600">📞</span>
              <span>Call Us: 0706560560 (Head Office)</span>
            </p>
            <p className="flex items-center space-x-2">
              <span className="text-blue-600">✉️</span>
              <span>online@thilakawardhana.com</span>
            </p>
            <p>No. 76/1, Kandy Road, Kiribathgoda</p>
            <p><strong>Opening Hours:</strong><br />Everyday: 9:00AM - 6:00PM</p>
          </div>
        </div>
      </div>

      {/* Find Our Branches Section */}
      <div className="w-full max-w-6xl text-center mt-12">
        <h2 className="text-2xl font-bold text-gray-900">Find Our Branches</h2>
        <p className="text-gray-600 mt-2">
          Share information about your brand with your customers. Describe a product, make announcements, or welcome customers to your store.
        </p>
        <button className="mt-4 px-6 py-2 border-2 border-blue-700 text-blue-700 rounded-lg hover:bg-blue-700 hover:text-white transition duration-300">
          Find Locations
        </button>

        {/* Social Media Icons */}
        <div className="flex justify-center space-x-4 mt-4">
          <a href="#" className="text-blue-700 text-2xl hover:text-blue-900">
            <FaFacebookF />
          </a>
          <a href="#" className="text-blue-700 text-2xl hover:text-blue-900">
            <FaInstagram />
          </a>
          <a href="#" className="text-blue-700 text-2xl hover:text-blue-900">
            <FaTiktok />
          </a>
          <a href="#" className="text-blue-700 text-2xl hover:text-blue-900">
            <FaYoutube />
          </a>
        </div>
      </div>
    </div>
  );
}
