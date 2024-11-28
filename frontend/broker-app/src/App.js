import React from 'react';
import './App.css';
import { BrowserRouter as Router, Route, Routes } from 'react-router-dom';
import Sidebar from './components/Sidebar';
import PersonsPage from './pages/PersonsPage';
import Header from './components/Header';
import Login from './pages/Login';

function App() {
  return (
    <Router>
      <div className="flex flex-col min-h-screen">
        <Header />
        <div className="flex flex-grow">
          <Sidebar />
          <div className="flex-grow p-4">
            <Routes>
              <Route path="/login" element={<Login />} />
              <Route path="/broker/persons" element={<PersonsPage />} />
              <Route path="/broker/vehicles" element={<div>Vehicles Page Coming Soon...</div>} />
              <Route path="/" element={<Login />} />
            </Routes>
          </div>
        </div>
      </div>
    </Router>
  );
}

export default App;
