import axios, {isAxiosError} from "axios";

export async function registerUser(formData) {
    try {
        const url = 'http://localhost:8080/api/auth'
        const { data } = await axios.post(url, formData)
        return data
    } catch (error) {
        if (isAxiosError(error) && error?.response?.data?.email) {
            throw new Error(error?.response?.data?.email)
        }
    }
}

export async function confirmAccount(formData) {
    try {
        const url = 'http://localhost:8080/api/auth/confirm-account'
        const { data } = await axios.post(url, formData)
        return data
    } catch (error) {
        if (isAxiosError(error) && error?.response?.data?.message) {
            throw new Error(error?.response?.data?.message)
        }
    }
}

export async function login(formData) {
    try {
        const url = 'http://localhost:8080/api/auth/login'
        const { data } = await axios.post(url, formData)
        console.log(data);
        const local = {
            token: data.token,
            email: data.email,
        }
        localStorage.setItem('AUTH_TOKEN', JSON.stringify(local))
        return data
    } catch (error) {
        if (isAxiosError(error) && error?.response?.data?.message) {
            throw new Error(error?.response?.data?.message)
        }
    }
}

export async function searchAccount(formData) {
    try {
        const url = 'http://localhost:8080/api/auth/search-account'
        const { data } = await axios.post(url, formData)
        return data
    } catch (error) {
        if (isAxiosError(error) && error?.response?.data?.message) {
            throw new Error(error?.response?.data?.message)
        }
    }
}

export async function validateToken(formData) {
    try {
        const url = 'http://localhost:8080/api/auth/validate-token'
        const { data } = await axios.post(url, formData)
        return data
    } catch (error) {
        if (isAxiosError(error) && error?.response?.data?.message) {
            throw new Error(error?.response?.data?.message)
        }
    }
}

export async function changePassword(formData) {
    try {
        const token = formData.token
        const dataForm = {
            password: formData.password
        }
        const url = 'http://localhost:8080/api/auth/change-password/'+token
        const { data } = await axios.post(url, dataForm)
        return data
    } catch (error) {
        if (isAxiosError(error) && error?.response?.data?.message) {
            throw new Error(error?.response?.data?.message)
        }
    }
}