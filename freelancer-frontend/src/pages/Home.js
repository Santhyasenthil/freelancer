import React from 'react';

const Home = () => {
  return (
    <div style={{ textAlign: 'center', padding: '100px' }}>
      <h1>Welcome to DevMarket</h1>
      <p>Find the best freelancers or start your journey as a freelancer.</p>
      <div style={{ marginTop: '20px' }}>
        <a href="/signup">Get Started</a> | <a href="/login">Login</a>
      </div>
    </div>
  );
};

export default Home;