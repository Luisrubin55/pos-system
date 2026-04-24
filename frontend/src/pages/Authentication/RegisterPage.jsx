import { useMutation } from '@tanstack/react-query';
import { useForm } from 'react-hook-form';
import { Link } from 'react-router-dom'
import { registerUser } from '../../api/AuthApi';
import { toast } from 'react-toastify';
import { useNavigate } from 'react-router-dom';

function RegisterPage() {

  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate()

  const {mutateAsync} = useMutation({
    mutationFn: registerUser,
    onSuccess: (data) => {
      toast.success(data?.message)
      navigate('/succes-register')
      reset()
    },
    onError: (error) => {
      toast.error(error?.message)
      reset()
    }
  })

  const onChangeForm = (formData) => {
    mutateAsync(formData)
  }

  return (
    <>
      <div className='flex justify-center'>
        <div className='w-full max-w-md'>
          <div>
            <h1 className='text-center text-4xl font-bold'>Crea una cuenta</h1>
            <div className='mt-5'>
              <form
                className='flex flex-col gap-5'
                onSubmit={handleSubmit(onChangeForm)}
              >
                <div className='flex flex-col'>
                  <label htmlFor="name">Nombre</label>
                  <input
                    type="text"
                    id='name'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Ingresa tu nombre'
                    {...register('name', { required: "El nombre es obligatorio" })}
                  />
                </div>
                <div className='flex flex-col'>
                  <label htmlFor="paternalSurname">Apellido Paterno</label>
                  <input
                    type="text"
                    id='paternalSurname'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Ingresa tu apellido'
                    {...register('paternalSurname', { required: "El apellido es obligatorio" })}
                  />
                </div>
                <div className='flex flex-col'>
                  <label htmlFor="maternalSurname">Apellido Materno</label>
                  <input
                    type="text"
                    id='maternalSurname'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    placeholder='Ingresa tu apellido'
                    {...register('maternalSurname', { required: "El apellido es obligatorio" })}
                  />
                </div>
                <div className='flex flex-col'>
                  <label htmlFor="birthdate">Fecha de Nacimiento</label>
                  <input
                    type="date"
                    id='birthdate'
                    className='w-full p-2 border border-gray-300 rounded-md'
                    {...register('birthdate', { required: "La fecha de nacimiento es obligatoria" })}
                  />
                </div>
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
                <h1>¿Ya tienes una cuenta? <Link to="/login" className='text-lime-600 hover:text-lime-500 font-semibold'>Inicia Sesión</Link></h1>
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

export default RegisterPage