import { Link, Outlet } from 'react-router-dom'
import Logo from '../components/utils/Logo'
import { ToastContainer } from 'react-toastify'

function AuthLayout() {

  return (
    <>
      <header className='w-full'>
        <nav className='p-3'>
          <div className='p-3 text-end'>
            <Link>¿Necesitas ayuda?</Link>
          </div>
        </nav>
      </header>

      <main className='mt-5'>
        <div className='flex flex-col items-center justify-center gap-5 '>
          <div>
            <Logo />
          </div>
          <div>
            <h1 className='text-2xl text-gray-800'>Un sistema, todos tus negocios</h1>
          </div>
          <div className='w-4xl'>
              <Outlet />
          </div>
        </div>
      </main>
      <ToastContainer />
    </>
  )
}

export default AuthLayout