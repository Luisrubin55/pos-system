import React from 'react'
import { useForm } from 'react-hook-form'
import Logo from '../../components/utils/Logo'
import { Link, useNavigate } from 'react-router-dom'
import { useMutation } from '@tanstack/react-query'
import { login } from '../../api/AuthApi'
import { toast } from 'react-toastify'

function LoginPage() {

  const { register, handleSubmit, formState: { errors } } = useForm()
  const navigate = useNavigate()

  const {mutateAsync} = useMutation({
    mutationFn: login,
    onSuccess: (data) => {
     toast.success("Bienvenido de nuevo")
     navigate('/')
    },
    onError: (error) => {
      toast.error(error.message)
    }
  })

  const onChangeForm = (formData) => {
      mutateAsync(formData)
  } 


  return (
    <>
      <div className='flex justify-center'>
        <div>
          <div>
            <h1 className='text-center text-4xl font-bold'>Ingresa a tu cuenta</h1>
            <div className='mt-5'>
              <form 
                className='flex flex-col gap-5'
                onSubmit={handleSubmit(onChangeForm)}
              >
                <div className='flex flex-col'>
                  <label htmlFor="email">Correo electrónico</label>
                  <input
                    type="text"
                    id='email'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Ingresa tu correo electronico'
                    {...register('email', { required: "El correo electrónico es obligatorio" })}
                  />
                </div>
                <div className='flex flex-col'>
                  <div className='flex justify-between'>
                    <label htmlFor="password">Contraseña</label>
                    <Link 
                      to="/recover-account"
                      className='text-lime-600 hover:text-lime-500 font-semibold'
                    >¿Olvidaste tu contraseña?</Link>
                  </div>
                  <input
                    type="password"
                    id='password'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Ingresa tu contraseña'
                    {...register('password', { required: "La contraseña es obligatoria" })}
                  />
                </div>
                <input 
                  type="submit" 
                  value="Ingresar"
                  className='w-full p-2 bg-blue-800 text-white rounded-md cursor-pointer hover:bg-blue-600 transition-colors'
                />
                <h1>¿Aun no tienes una cuenta? <Link to="/register" className='text-lime-600 hover:text-lime-500 font-semibold'>Regístrate aquí</Link></h1>
              </form>
              <div>

              </div>
            </div>
          </div>
        </div>
      </div>
    </>
  )
}

export default LoginPage