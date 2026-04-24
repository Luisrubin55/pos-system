import { useMutation } from '@tanstack/react-query';
import React, { use } from 'react'
import { useForm } from 'react-hook-form';
import { Link } from 'react-router-dom'
import { searchAccount } from '../../api/AuthApi';
import { toast } from 'react-toastify';

function ForgotPasswordPage() {

  const {register, handleSubmit, formState: { errors }, reset} = useForm();

  const {mutateAsync} = useMutation({
    mutationFn: searchAccount,
    onSuccess: (data) => {
     toast.success("Token de recuperanción enviado, revisa tu correo electronico")
     reset()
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
            <h1 className='text-center text-4xl font-bold'>Recupera tu cuenta</h1>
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

export default ForgotPasswordPage