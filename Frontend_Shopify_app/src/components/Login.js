import React, { useState } from 'react'
import {jwtDecode} from 'jwt-decode';

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [loginError, setLoginError] = useState(null);

 function doLogin(event) {
  event.preventDefault();

  const loginRequestData = {
    email,
    password
  };

  fetch(`${process.env.REACT_APP_API_URL}/users/login`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(loginRequestData)
  })
    .then(resp => {
      if (!resp.ok) {
        throw new Error("Invalid Email or Password");
      }
      return resp.json();
    })
    .then(data => {

      console.log("Login Response:", data);

      // Check what backend returns
      const receivedToken = data.jwtToken || data.token || data.accessToken;

      if (!receivedToken) {
        alert("JWT Token not found in response");
        console.log("Backend Response:", data);
        return;
      }

      const decodedToken = jwtDecode(receivedToken);

      console.log("Decoded Token:", decodedToken);

      const tokenSubject = decodedToken.sub || "";
      const parts = tokenSubject.split(',');
      const userId = parts[0] || "";
      const userEmail = parts[1] || "";
      const userName = parts[2] || "";
      const userRoles = tokenSubject.includes('[') ? tokenSubject.split('[')[1] : "";

      localStorage.setItem("token", receivedToken);
      localStorage.setItem("userId", userId);
      localStorage.setItem("userName", userName);
      localStorage.setItem("userEmail", userEmail);
      localStorage.setItem("userRoles", userRoles);

      window.location.href = "/";
    })
    .catch(err => {
      console.error(err);
      setLoginError(err.message);
    });
}
  return (
     <div className="row mt-2 ">
      <div className="col-md-3 border rounded shadow mx-auto">
        <form onSubmit={doLogin}>
          <h2>Login</h2>
          { loginError &&
            <div className='alert alert-danger' role='alert'>
              {loginError}
            </div>
          }
          <div className="mb-3">
            <label className="form-label">Email </label>
            <input type="email" className="form-control" 
            name='email'
            onChange={(event)=>setEmail(event.target.value)}/>
          </div>
          <div className="mb-3">
            <label className="form-label">Password</label>
            <input type="password" className="form-control" 
            name="password"
            onChange={(event)=>setPassword(event.target.value)} />
          </div>
          <button type="submit" className="btn btn-primary">
            Login
          </button>
        </form>
      </div>
    </div>
  )
}