import { BrowserRouter, Route, Routes } from 'react-router-dom'
import AuthLayout from './layouts/AuthLayout'
import LoginPage from './pages/Authentication/LoginPage'
import RegisterPage from './pages/Authentication/RegisterPage'
import ForgotPasswordPage from './pages/Authentication/ForgotPasswordPage'
import ConfirmAccountPage from './pages/Authentication/ConfirmAccountPage'
import PresentationHome from './pages/Authentication/PresentationHome'
import AdminLayout from './layouts/AdminLayout'
import SuccesRegisterPage from './pages/Authentication/SuccesRegisterPage'
import RecoverPasswordPage from './pages/Authentication/RecoverPasswordPage'

function RouterApp() {
  return (
    <BrowserRouter>
        <Routes>
            <Route path='/about-us' element={<PresentationHome />} />
            <Route element={<AuthLayout />}>
                <Route path='/login' element={<LoginPage />} />
                <Route path='/register' element={<RegisterPage />} />
                <Route path='/succes-register' element={<SuccesRegisterPage />} />
                <Route path='/recover-account' element={<ForgotPasswordPage />} />
                <Route path='/change-password/:token' element={<RecoverPasswordPage />} />
                <Route path='/confirm-account/:token' element={<ConfirmAccountPage />} />
            </Route>
            <Route path='/' element={<AdminLayout />} >
            </Route>
        </Routes>
    </BrowserRouter>
  )
}

export default RouterApp