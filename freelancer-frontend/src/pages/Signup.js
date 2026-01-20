import React, { useState } from 'react';
import { useDispatch } from 'react-redux';
import { registerUser } from '../features/authSlice';

const Signup = () => {
  const [formData, setFormData] = useState({ username: '', email: '', password: '', role: 'CLIENT' });
  const dispatch = useDispatch();

  const handleSubmit = (e) => {
    e.preventDefault();
    dispatch(registerUser(formData));
    alert("Signup process started! Check Backend.");
  };

  return (
    <div style={{ padding: '50px', maxWidth: '400px', margin: 'auto' }}>
      <h2>Create Freelancer Account</h2>
      <form onSubmit={handleSubmit}>
        <input type="text" placeholder="Username" onChange={(e) => setFormData({...formData, username: e.target.value})} required /><br/><br/>
        <input type="email" placeholder="Email" onChange={(e) => setFormData({...formData, email: e.target.value})} required /><br/><br/>
        <input type="password" placeholder="Password" onChange={(e) => setFormData({...formData, password: e.target.value})} required /><br/><br/>
        <select onChange={(e) => setFormData({...formData, role: e.target.value})}>
          <option value="CLIENT">Client</option>
          <option value="FREELANCER">Freelancer</option>
        </select><br/><br/>
        <button type="submit">Sign Up</button>
      </form>
    </div>
  );
};

export default Signup;