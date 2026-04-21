import React, { useState } from 'react'
import axios from "axios"
import {toast} from "react-toastify"

function Signin() {


    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [loading, setLoading] = useState(false)
    

    const handleLogin = async (e) => {
        e.preventDefault()
        setLoading(true)
        
        try{
            const resp = await axios.post("http://localhost:8080/auth/login", {email, password})
            toast.success(resp.data)
        }
        catch(err){
            toast.error(err.response?.data || 'Login failed' )
        }
        finally{
            setLoading(false)
        }
    }



  return (
    <div className="flex flex-col items-center mt-10">

        <h2 className="text-2xl mb-4">Sign In</h2>

        <form onSubmit={handleLogin} className="flex flex-col gap-4 w-1/3 p-10 shadow bg-white rounded">

            <input 
                type="email" 
                placeholder="enter email"
                className="p-2 shadow rounded"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
            />

            <input 
                type="password"
                placeholder="enter password"
                className="p-2 shadow rounded" 
                onChange={(e) => setPassword(e.target.value)}
                value={password}
                required   
            />

            <button 
                type="submit"
                className={`bg-blue-700 text-white font-bold hover:text-white hover:bg-blue-700 p-2 ${loading ? "opacity-50 cursor-not-allowed" : ""}`}
                disabled={loading}
            >
                {loading ? "Logging in..." : "Login"}
                
            </button>

        </form>

    </div>
  )
}

export default Signin
