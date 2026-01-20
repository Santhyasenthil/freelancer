import React, { Suspense, lazy } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import './App.css';

// Lazy Loading Pages - Case sensitive paths
const Home = lazy(() => import('./pages/Home'));
const Login = lazy(() => import('./pages/Login'));
const Signup = lazy(() => import('./pages/Signup'));

function App() {
  return (
    <Router>
      {/* Suspense handles the loading state while lazy components are being fetched */}
      <Suspense fallback={
        <div className="loading">
          <h2>Loading Application...</h2>
        </div>
      }>
        <Routes>
          {/* Main Landing Page */}
          <Route path="/" element={<Home />} />
          
          {/* Authentication Pages */}
          <Route path="/login" element={<Login />} />
          <Route path="/signup" element={<Signup />} />
          
          {/* 404 Route - Optional but professional */}
          <Route path="*" element={
            <div style={{ textAlign: 'center', padding: '50px' }}>
              <h1>404 - Page Not Found</h1>
              <a href="/">Go Back Home</a>
            </div>
          } />
        </Routes>
      </Suspense>
    </Router>
  );
}

export default App;