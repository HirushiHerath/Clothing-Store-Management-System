import React from "react";
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import Header from './Components/Header/Header';
import Navbar from './Components/Navbar/Navbar';
import Home from "./Home/Home";
import Contact from "./Contact Us/Contact";
import About from "./About/About";
import Login from "./Login/Login";
import Layout from './Components/Layout'; 
import Tops from './Products/Tops/Tops';
import WorkTops from './Products/Tops/WorkTops';
import Tees from './Products/Tops/Tees';
import AllTops from './Products/Tops/AllTops';
import CasualPants from './Products/Bottoms/CasualPants';
import WorkwearPants from './Products/Bottoms/WorkwearPants';
import Shorts from './Products/Bottoms/Shorts';
import TopsDetail from './Products/TopsDetail';
import AllBottoms from "./Products/Bottoms/AllBottoms";
import WorkwearDress from "./Products/Dresses/WorkwearDress";
import CasualDress from "./Products/Dresses/CasualDress";
import AllDresses from './Products/Dresses/AllDresses';
import NewArrivals from './Products/NewArrivals';


function App() {
  return (
    <Router>
     
          <Routes>
            <Route element={<Layout />}>
            <Route path="/" element={<Home />} />  
            <Route path="/contact" element={<Contact />} />  
            <Route path="/about" element={<About />} />

            <Route path="/alltops" element={<AllTops />} />
            <Route path="/tops" element={<Tops />} />
            <Route path="/worktops" element={<WorkTops />} />
            <Route path="/tees" element={<Tees />} />
            <Route path="/tops/:id" element={<TopsDetail />} />

            <Route path="/allbottoms" element={<AllBottoms />} />
            <Route path="/CasualPants" element={<CasualPants />} />
            <Route path="/WorkwearPants" element={<WorkwearPants />} />
            <Route path="/shorts" element={<Shorts />} />

            <Route path="/alldresses" element={<AllDresses />} />
            <Route path="/casualdress" element={<CasualDress />} />
            <Route path="/workweardress" element={<WorkwearDress />} />

            <Route path="/new-arrivals" element={<NewArrivals />} />

          </Route>
          
          <Route path="/login" element={<Login />} /> 
          </Routes>
          
    </Router>
  );
}

export default App;
