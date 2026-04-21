import React, { useState } from 'react'
import axios from 'axios'
import { toast } from 'react-toastify'

function SignUp() {

    const [username, setUsername] = useState("")
    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [loading, setLoading] = useState(false)


    const handleRegister = async (e) =>{

        e.preventDefault();
        setLoading(true)

        try{
            const resp = await axios.post("http://localhost:8080/auth/register", {
                username, email, password
            })
            toast.success(resp.data)
        }
        catch(err){
            toast.error(err.response?.data || "Registeration failed")
        }
        finally{
            setLoading(false)
        }
    }


  return (
    <div className="flex flex-col items-center mt-10 ">
      <h2 className="text-2xl mb-4">Sign Up</h2>
      <form onSubmit={handleRegister} className="flex flex-col gap-4 w-1/3 p-10 shadow bg-white rounded">
        <input
          type="text"
          placeholder="Username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
          className="p-2 shadow rounded"
          required
        />
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          className="p-2 shadow rounded"
          required
        />
        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          className="p-2 shadow rounded"
          required
        />
        <button 
            type="submit" 
            className={`bg-green-600 text-white py-2 rounded hover:bg-green-800 ${loading ? "" : ""}`}
            disabled = {loading}
        >
            {loading ? "Register..." : "Register"}
        </button>

        

      </form>
    </div>
  )
}

export default SignUp
