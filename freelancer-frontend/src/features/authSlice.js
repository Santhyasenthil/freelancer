import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';

export const registerUser = createAsyncThunk('auth/register', async (userData) => {
  const response = await fetch('http://localhost:8080/api/auth/signup', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(userData),
  });
  return response.json();
});

const authSlice = createSlice({
  name: 'auth',
  initialState: { user: null, loading: false },
  reducers: {
    logout: (state) => { state.user = null; localStorage.removeItem('token'); }
  },
  extraReducers: (builder) => {
    builder.addCase(registerUser.fulfilled, (state, action) => { state.user = action.payload; });
  }
});

export const { logout } = authSlice.actions;
export default authSlice.reducer;