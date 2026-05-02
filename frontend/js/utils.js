/**
 * utils.js – Shared utility functions used across all CleanDrop AI frontend pages.
 */

/* ── Toast Notification System ── */

/**
 * Show a non-blocking toast notification.
 *
 * @param {string} message  - Message text to display
 * @param {'success'|'error'|'info'} type - Visual style of the toast
 */
function showToast(message, type = 'info') {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        document.body.appendChild(container);
    }

    const icons = { success: '✅', error: '❌', info: 'ℹ️' };

    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `<span class="toast-icon">${icons[type]}</span> ${message}`;
    container.appendChild(toast);

    // Auto-remove after 4 seconds (CSS animation handles fade-out at 3.5s)
    setTimeout(() => toast.remove(), 4000);
}

/* ── Authentication Helpers ── */

/**
 * Retrieve the stored JWT token from sessionStorage.
 * @returns {string|null}
 */
function getToken() {
    return sessionStorage.getItem('cd_token');
}

/**
 * Retrieve the current user info object from sessionStorage.
 * @returns {{userId, role, fullname, loginname}|null}
 */
function getUser() {
    const user = sessionStorage.getItem('cd_user');
    return user ? JSON.parse(user) : null;
}

/**
 * Check if a user is logged in (token exists).
 * @returns {boolean}
 */
function isLoggedIn() {
    return !!getToken();
}

/**
 * Check if the current user has the ADMIN role.
 * @returns {boolean}
 */
function isAdmin() {
    const user = getUser();
    return user && user.role === 'ADMIN';
}

/**
 * Log the user out – clears sessionStorage and redirects to login.
 */
function logout() {
    sessionStorage.removeItem('cd_token');
    sessionStorage.removeItem('cd_user');
    window.location.href = '../pages/login.html';
}

/**
 * Redirect to login if user is not authenticated.
 * Call at the top of each protected page.
 */
function requireAuth() {
    if (!isLoggedIn()) {
        window.location.href = '../pages/login.html';
    }
}

/**
 * Redirect to login if user is not an ADMIN.
 */
function requireAdmin() {
    requireAuth();
    if (!isAdmin()) {
        showToast('Access denied – Admin only', 'error');
        window.location.href = '../pages/dashboard.html';
    }
}

/* ── Format Helpers ── */

/**
 * Format a number as Indian Rupee currency string.
 * @param {number} amount
 * @returns {string} e.g. "₹14,999.00"
 */
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR' }).format(amount);
}

/**
 * Format an ISO date string or LocalDate array to a readable string.
 * @param {string|Array} date
 * @returns {string}
 */
function formatDate(date) {
    if (!date) return '—';
    if (Array.isArray(date)) {
        const [year, month, day] = date;
        return new Date(year, month - 1, day).toLocaleDateString('en-IN', { day: '2-digit', month: 'short', year: 'numeric' });
    }
    return new Date(date).toLocaleDateString('en-IN', { day: '2-digit', month: 'short', year: 'numeric' });
}

/**
 * Generate an HTML badge element for order/payment status.
 * @param {string} status - e.g. "PENDING", "ACCEPTED"
 * @returns {string} HTML string
 */
function statusBadge(status) {
    if (!status) return '';
    const cls = status.toLowerCase();
    return `<span class="badge badge-${cls}">${status}</span>`;
}

/**
 * Show a full-page loading overlay. Call hideLoading() to dismiss it.
 */
function showLoading() {
    const overlay = document.getElementById('loading-overlay');
    if (overlay) overlay.classList.remove('hidden');
}

/**
 * Hide the full-page loading overlay.
 */
function hideLoading() {
    const overlay = document.getElementById('loading-overlay');
    if (overlay) overlay.classList.add('hidden');
}

/* ── Chatbot Initialiser ── */

/**
 * Initialise the floating chatbot widget on any page.
 * Appends the chatbot HTML to body and wires up event handlers.
 */
function initChatbot() {
    // Inject chatbot HTML if not already present
    if (document.getElementById('chatbot-widget')) return;

    const widget = document.createElement('div');
    widget.id = 'chatbot-widget';
    widget.innerHTML = `
      <button class="chatbot-toggle" id="chatbot-toggle-btn" title="Open AI Assistant">💧</button>
      <div class="chatbot-window hidden" id="chatbot-window">
        <div class="chatbot-header">
          <div class="chatbot-title">
            <span class="chatbot-status"></span>
            💧 CleanDrop AI Assistant
          </div>
          <button id="chatbot-close-btn" style="background:none;border:none;color:var(--text-muted);cursor:pointer;font-size:1.1rem;">✕</button>
        </div>
        <div class="chatbot-messages" id="chatbot-messages">
          <div class="chat-message bot">
            <div class="chat-avatar">🤖</div>
            <div class="chat-bubble">
              Hello! I'm your CleanDrop AI assistant. Ask me anything about our water purifiers, orders, or payments!
            </div>
          </div>
        </div>
        <div class="chatbot-input-area">
          <input type="text" id="chatbot-input" placeholder="Ask a question…" autocomplete="off"/>
          <button class="btn btn-primary btn-sm" id="chatbot-send-btn">➤</button>
        </div>
      </div>`;
    document.body.appendChild(widget);

    // Toggle visibility
    document.getElementById('chatbot-toggle-btn').addEventListener('click', () => {
        const win = document.getElementById('chatbot-window');
        const btn = document.getElementById('chatbot-toggle-btn');
        win.classList.toggle('hidden');
        btn.classList.toggle('hidden');
    });

    document.getElementById('chatbot-close-btn').addEventListener('click', () => {
        document.getElementById('chatbot-window').classList.add('hidden');
        document.getElementById('chatbot-toggle-btn').classList.remove('hidden');
    });

    // Send message on button click or Enter key
    const sendMessage = async () => {
        const input = document.getElementById('chatbot-input');
        const question = input.value.trim();
        if (!question) return;

        appendChatMessage(question, 'user');
        input.value = '';

        try {
            const user = getUser();
            const payload = { question, customerId: user?.role === 'CUSTOMER' ? user.userId : null };
            const data = await ChatbotAPI.ask(payload);
            appendChatMessage(data.response, 'bot');
        } catch (err) {
            appendChatMessage('Sorry, I could not connect to the server. Please try again later.', 'bot');
        }
    };

    document.getElementById('chatbot-send-btn').addEventListener('click', sendMessage);
    document.getElementById('chatbot-input').addEventListener('keydown', (e) => {
        if (e.key === 'Enter') sendMessage();
    });
}

/**
 * Append a chat message bubble to the chatbot message list.
 * @param {string} text   - Message content
 * @param {'user'|'bot'} sender - Who is sending the message
 */
function appendChatMessage(text, sender) {
    const container = document.getElementById('chatbot-messages');
    const avatar    = sender === 'bot' ? '🤖' : '👤';
    const div = document.createElement('div');
    div.className = `chat-message ${sender}`;
    div.innerHTML = `
      <div class="chat-avatar">${avatar}</div>
      <div class="chat-bubble">${text}</div>`;
    container.appendChild(div);
    container.scrollTop = container.scrollHeight;
}

/* ── Navbar Builder ── */

/**
 * Inject the navigation bar into a #navbar-container element.
 * Automatically hides/shows Admin vs Customer links.
 *
 * @param {string} activePage - The key of the current page for highlighting active link
 */
function buildNavbar(activePage = '') {
    const container = document.getElementById('navbar-container');
    if (!container) return;

    const user = getUser();
    const role = user?.role;

    const adminLinks = `
      <a href="dashboard.html"   class="nav-link ${activePage==='dashboard'?'active':''}" id="nav-dashboard">📊 <span>Dashboard</span></a>
      <a href="products.html"    class="nav-link ${activePage==='products'?'active':''}" id="nav-products">💧 <span>Products</span></a>
      <a href="admin-orders.html" class="nav-link ${activePage==='orders'?'active':''}" id="nav-orders">📦 <span>Orders</span></a>
      <a href="admin-payments.html" class="nav-link ${activePage==='payments'?'active':''}" id="nav-payments">💳 <span>Payments</span></a>
      <a href="admin-customers.html" class="nav-link ${activePage==='customers'?'active':''}" id="nav-customers">👥 <span>Customers</span></a>
      <a href="admin-chatbot.html" class="nav-link ${activePage==='chatbot'?'active':''}" id="nav-chatbot">🤖 <span>Chatbot</span></a>
      <a href="profile.html"     class="nav-link ${activePage==='profile'?'active':''}" id="nav-profile">👤 <span>Profile</span></a>`;

    const customerLinks = `
      <a href="dashboard.html"   class="nav-link ${activePage==='dashboard'?'active':''}" id="nav-dashboard">🏠 <span>Home</span></a>
      <a href="products.html"    class="nav-link ${activePage==='products'?'active':''}" id="nav-products">💧 <span>Products</span></a>
      <a href="my-orders.html"   class="nav-link ${activePage==='orders'?'active':''}" id="nav-orders">📦 <span>My Orders</span></a>
      <a href="my-payments.html" class="nav-link ${activePage==='payments'?'active':''}" id="nav-payments">💳 <span>Payments</span></a>
      <a href="profile.html"     class="nav-link ${activePage==='profile'?'active':''}" id="nav-profile">👤 <span>Profile</span></a>`;

    container.innerHTML = `
      <nav class="navbar flex-between">
        <a href="dashboard.html" class="navbar-brand" id="nav-brand">
          <div class="brand-icon">💧</div>
          CleanDrop <span class="brand-ai">AI</span>
        </a>
        <div class="navbar-nav" id="main-nav-links">
          ${role === 'ADMIN' ? adminLinks : customerLinks}
        </div>
        <div style="display:flex;align-items:center;gap:0.75rem;">
          <div class="nav-user-badge">
            <span class="dot"></span>
            ${user?.fullname || 'User'} (${role || ''})
          </div>
          <button class="btn btn-outline btn-sm" id="logout-btn" onclick="logout()">Logout</button>
        </div>
      </nav>`;
}
