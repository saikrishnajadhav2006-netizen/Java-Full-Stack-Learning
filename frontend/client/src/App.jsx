import Products from "./assets/Products";
import React, { useState } from 'react';

function App() {
  var [a,b] = useState(69);
  return (

    <>
   <div className="w-full h-screen bg-black flex justify-center items-center">
      <Products naam={{a,b} }/>
      <button onClick={()=>{b(a+1)}} className="bg-blue-500 text-white px-4 py-2 rounded">Increment</button>
    </div>
    </>
    
   
  
  )
}

export default App