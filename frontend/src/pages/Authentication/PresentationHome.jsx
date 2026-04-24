import React from 'react'
import { Link } from 'react-router-dom'

function PresentationHome() {
  return (
    <>
      <header className='bg-gray-950 w-full'>
        <nav className='flex justify-between items-center'>
          <div className=''>
            <Link to="/about-us" className='p-2'>
              <img src="/Logotipo.png" alt="Logo AxisPOS" className='w-52' />
            </Link>
          </div>
          <div className='p-3'>
            <Link to="/login" className='mr-4 text-blue-600 hover:text-blue-800 font-bold'>Iniciar Sesión</Link>
            <Link to="/register" className='text-green-600 hover:text-green-800 font-bold'>Registrarse</Link>
          </div>
        </nav>
      </header>
      <div className='container mx-auto px-4 py-8 grid grid-cols-2 gap-8 items-center'>
        <div>
          <h2 className='text-6xl font-bold text-gray-950'><span className='text-blue-700'>Axis</span><span className='text-lime-500'>POS</span>: Control total, ventas sin límites</h2>
        </div>

        <div>

        </div>

      </div>
    </>
  )
}

export default PresentationHome