const API_BASE_URL = 'http://localhost:8080/api';

// Utility to get auth token
function getToken() {
    return localStorage.getItem('token');
}

function getUser() {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user) : null;
}

// Generic Fetch Wrapper
async function apiCall(endpoint, method = 'GET', body = null) {
    const headers = {
        'Content-Type': 'application/json'
    };

    // Note: We bypassed actual Spring Security for simplicity, 
    // but in a real app we would send the token:
    const token = getToken();
    if (token) {
        headers['Authorization'] = `Bearer ${token}`;
    }

    const options = {
        method,
        headers
    };

    if (body) {
        options.body = JSON.stringify(body);
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, options);
        let data = null;
        try {
            data = await response.json();
        } catch(e) { /* might not be JSON */ }

        if (!response.ok) {
            throw new Error(data ? data.message || data : `Error ${response.status}`);
        }
        return data;
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}
