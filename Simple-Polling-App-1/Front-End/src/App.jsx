// import { useState } from 'react'
// import './App.css'
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import Header from "./Pages/Header/Header";
import Signup from "./Pages/Auth/Signup/Signup";
import Login from "./Pages/Auth/Login/Login";

function App() {
  return (
    <>
      <Router>
        <Header></Header>

        <Routes>
          <Route path="/register" element={<Signup />}></Route>

          <Route path="/login" element={<Login />}></Route>
        </Routes>
      </Router>
    </>
  );
}

export default App;
