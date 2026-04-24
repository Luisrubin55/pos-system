import axios from "axios";

const api = axios.create({
    baseURL:import.meta.env.VITE_APP_API_UR,
})

api.interceptors.request.use((config) => {
    const data = localStorage.getItem("AUTH_TOKEN")
    const {token} = JSON.parse(data)
    if (token) {
        config.headers.Authorization = `Bearer ${token}`
    }
    return config
})

export default api;