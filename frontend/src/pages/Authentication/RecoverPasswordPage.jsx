import React from 'react'
import { useForm } from 'react-hook-form';
import { Link } from 'react-router-dom';

function RecoverPasswordPage() {
  const {register, handleSubmit, formState: { errors }, reset, watch} = useForm();

  const onChangeForm = (formData) => {
      console.log(formData);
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
                  <label htmlFor="password">Contraseña</label>
                  <input
                    type="password"
                    id='password'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Ingresa tu nueva contraseña'
                    {...register('password', { required: "Ingresa tu nueva contraseña" })}
                  />
                </div>
                <div className='flex flex-col'>
                  <label htmlFor="confirmPassword">Confirma tu contraseña</label>
                  <input
                    type="password"
                    id='confirmPassword'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Confirma tu nueva contraseña'
                    {...register('confirmPassword', { 
                      required: "Confirma tu nueva contraseña",
                      validate: value => value === watch('password') || "Las contraseñas no coinciden"
                    })}
                  />
                  {errors.confirmPassword && <p className="text-red-500">{errors.confirmPassword.message}</p>}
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

export default RecoverPasswordPage