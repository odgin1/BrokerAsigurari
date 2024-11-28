import axios from "axios";

const axiosInstance = axios.create({
  baseURL: "http://localhost:12000", // Backend base URL
  withCredentials: true, // Ensures cookies and credentials are sent with requests
});

export default axiosInstance;
