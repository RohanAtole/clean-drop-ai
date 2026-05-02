/**
 * api.js – Centralised API communication layer for CleanDrop AI frontend.
 * All fetch calls go through this module, which automatically attaches JWT tokens.
 */

const API_BASE = 'http://localhost:8080/api';

/**
 * Core fetch wrapper – attaches Authorization header if JWT token exists in localStorage.
 *
 * @param {string} endpoint  - API path relative to API_BASE (e.g. '/products')
 * @param {object} options   - Standard fetch options (method, body, headers, etc.)
 * @returns {Promise<any>}   - Parsed JSON response or throws an error
 */
async function apiFetch(endpoint, options = {}) {
    const token = sessionStorage.getItem('cd_token');

    const defaultHeaders = {
        'Content-Type': 'application/json',
    };
    if (token) {
        defaultHeaders['Authorization'] = `Bearer ${token}`;
    }

    const config = {
        ...options,
        headers: {
            ...defaultHeaders,
            ...(options.headers || {}),
        },
    };

    const response = await fetch(`${API_BASE}${endpoint}`, config);

    // Handle 401 – token expired or invalid
    if (response.status === 401) {
        sessionStorage.clear();
        window.location.href = '/frontend/pages/login.html';
        return;
    }

    // Attempt to parse JSON body
    let data;
    const contentType = response.headers.get('content-type');
    if (contentType && contentType.includes('application/json')) {
        data = await response.json();
    } else {
        data = null;
    }

    if (!response.ok) {
        const errorMessage = data?.message || data?.error || `HTTP error ${response.status}`;
        throw new Error(errorMessage);
    }

    return data;
}

/* ────────────────────────────────────────────
   AUTH
──────────────────────────────────────────── */

/** Register a new Admin or Customer */
const AuthAPI = {
    register: (payload) => apiFetch('/auth/register', { method: 'POST', body: JSON.stringify(payload) }),
    login:    (payload) => apiFetch('/auth/login',    { method: 'POST', body: JSON.stringify(payload) }),
};

/* ────────────────────────────────────────────
   PRODUCTS
──────────────────────────────────────────── */

const ProductAPI = {
    getAll:      ()        => apiFetch('/products'),
    getById:     (id)      => apiFetch(`/products/${id}`),
    search:      (keyword) => apiFetch(`/products/search?keyword=${encodeURIComponent(keyword)}`),
    filterType:  (type)    => apiFetch(`/products/filter?type=${encodeURIComponent(type)}`),
    create:      (payload) => apiFetch('/products', { method: 'POST', body: JSON.stringify(payload) }),
    update:      (id, payload) => apiFetch(`/products/${id}`, { method: 'PUT', body: JSON.stringify(payload) }),
    delete:      (id)      => apiFetch(`/products/${id}`, { method: 'DELETE' }),
};

/* ────────────────────────────────────────────
   ORDERS
──────────────────────────────────────────── */

const OrderAPI = {
    create:          (payload)    => apiFetch('/orders', { method: 'POST', body: JSON.stringify(payload) }),
    getAll:          ()           => apiFetch('/orders'),
    getByCustomer:   (customerId) => apiFetch(`/orders/customer/${customerId}`),
    updateStatus:    (id, status) => apiFetch(`/orders/${id}/status`, { method: 'PUT', body: JSON.stringify({ status }) }),
    cancel:          (id)         => apiFetch(`/orders/${id}`, { method: 'DELETE' }),
};

/* ────────────────────────────────────────────
   PAYMENTS
──────────────────────────────────────────── */

const PaymentAPI = {
    initiate:        (payload)    => apiFetch('/payments', { method: 'POST', body: JSON.stringify(payload) }),
    getAll:          ()           => apiFetch('/payments'),
    getByCustomer:   (customerId) => apiFetch(`/payments/customer/${customerId}`),
};

/* ────────────────────────────────────────────
   CHATBOT
──────────────────────────────────────────── */

const ChatbotAPI = {
    ask:     (payload) => apiFetch('/chatbot/ask',    { method: 'POST', body: JSON.stringify(payload) }),
    getFaqs: ()        => apiFetch('/chatbot/faqs'),
    manage:  (payload) => apiFetch('/chatbot/manage', { method: 'POST', body: JSON.stringify(payload) }),
    delete:  (id)      => apiFetch(`/chatbot/${id}`,  { method: 'DELETE' }),
};

/* ────────────────────────────────────────────
   PROFILE
──────────────────────────────────────────── */

const ProfileAPI = {
    getAdmin:          (id)         => apiFetch(`/profile/admin/${id}`),
    updateAdmin:       (id, payload) => apiFetch(`/profile/admin/${id}`, { method: 'PUT', body: JSON.stringify(payload) }),
    getCustomer:       (id)         => apiFetch(`/profile/customer/${id}`),
    updateCustomer:    (id, payload) => apiFetch(`/profile/customer/${id}`, { method: 'PUT', body: JSON.stringify(payload) }),
    getAllCustomers:    ()           => apiFetch('/profile/customers'),
};
