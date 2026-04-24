import { useMutation } from '@tanstack/react-query'
import { Link, useParams } from 'react-router-dom'
import { confirmAccount } from '../../api/AuthApi'
import { useEffect, useState } from 'react'

function ConfirmAccountPage() {
  const [response, setResponse] = useState({})
  const { token } = useParams()
  
    const {mutateAsync} = useMutation({
    mutationFn: confirmAccount,
    onSuccess: (data) => {
     setResponse({
      message:data?.message,
      status: 'success'
    })
    },
    onError: (error) => {
      setResponse({
        message: error?.message,
        status: 'error'
      })
    }
  })


  useEffect(() => {
    if (token) {
      mutateAsync({ token })
    }
  }, [token])
  
  return (
    <>
        <div className='flex flex-col items-center justify-center gap-5'>
          <h1 className={`${response?.status === 'error' ? 'text-red-500' : 'text-blue-500'} text-2xl font-bold`}>
            {response?.message}
          </h1>
          {response?.status === 'success' && (
            <Link to='/login' className='text-blue-500 font-bold bg-blue-100 px-4 py-2 rounded hover:bg-blue-200 transition'>
              Iniciar Sesión
            </Link>
          )}
        </div>
    </>
  )
}

export default ConfirmAccountPage