# CleanDrop AI – Smart Water Purifier Management System

## 🚀 How to Run the Project

### Prerequisites
| Tool | Version | Download |
|------|---------|----------|
| Java JDK | 17+ | https://adoptium.net |
| Maven | 3.8+ | https://maven.apache.org |
| MySQL | 8.0+ | https://dev.mysql.com/downloads |
| VS Code / IntelliJ | Latest | IDE for opening frontend |

---

## 🗄️ Step 1 – Set Up MySQL Database

Open MySQL Workbench or MySQL CLI and run:

```sql
-- 1. Create database and tables
SOURCE /path/to/clean-drop-ai/database/schema.sql;

-- 2. Load sample data
SOURCE /path/to/clean-drop-ai/database/data.sql;
```

Or using MySQL CLI:
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
```

---

## ⚙️ Step 2 – Configure Backend

Open `backend/src/main/resources/application.properties` and update:

```properties
spring.datasource.username=root          # Your MySQL username
spring.datasource.password=root          # Your MySQL password
```

If your MySQL port is different from 3306, update the URL too.

---

## ▶️ Step 3 – Run the Spring Boot Backend

```bash
cd backend
mvn spring-boot:run
```

The API will start at: **http://localhost:8080**

To verify, open: http://localhost:8080/api/products (should return product list as JSON)

---

## 🌐 Step 4 – Open the Frontend

The frontend is pure HTML/CSS/JS. You can open it in two ways:

### Option A – VS Code Live Server (Recommended)
1. Install the **"Live Server"** extension in VS Code
2. Right-click `frontend/index.html` → **"Open with Live Server"**
3. Your browser will open at `http://127.0.0.1:5500`

### Option B – Direct file open
Simply double-click `frontend/index.html` in your file explorer.

> ⚠️ Note: Some browsers block fetch requests from `file://`. Use Live Server for best results.

---

## 🔐 Test Credentials

| Role | Username | Password |
|------|----------|----------|
| Admin | `admin` | `admin123` |
| Customer | `john_doe` | `customer123` |
| Customer | `jane_smith` | `customer123` |

---

## 📡 API Endpoints Reference

### Auth (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new account |
| POST | `/api/auth/login` | Login and get JWT |

### Products
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/products` | Public | List all products |
| GET | `/api/products/{id}` | Public | Get single product |
| GET | `/api/products/search?keyword=` | Public | Search by name |
| GET | `/api/products/filter?type=` | Public | Filter by type |
| POST | `/api/products` | Admin | Create product |
| PUT | `/api/products/{id}` | Admin | Update product |
| DELETE | `/api/products/{id}` | Admin | Delete product |

### Orders
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/orders` | Customer | Place an order |
| GET | `/api/orders` | Admin | All orders |
| GET | `/api/orders/customer/{id}` | Customer | My orders |
| PUT | `/api/orders/{id}/status` | Admin | Update status |
| DELETE | `/api/orders/{id}` | Customer | Cancel order |

### Payments
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/payments` | Customer | Make payment |
| GET | `/api/payments` | Admin | All payments |
| GET | `/api/payments/customer/{id}` | Customer | My payments |

### Chatbot
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/chatbot/ask` | Public | Ask chatbot |
| GET | `/api/chatbot/faqs` | Admin | List all FAQs |
| POST | `/api/chatbot/manage` | Admin | Add/edit FAQ |
| DELETE | `/api/chatbot/{id}` | Admin | Delete FAQ |

### Profile
| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | `/api/profile/admin/{id}` | Admin | Admin profile |
| PUT | `/api/profile/admin/{id}` | Admin | Update admin |
| GET | `/api/profile/customer/{id}` | Customer | Customer profile |
| PUT | `/api/profile/customer/{id}` | Customer | Update customer |
| GET | `/api/profile/customers` | Admin | All customers |

---

## 🔒 JWT Authentication Flow

```
1. Client → POST /api/auth/login { role, loginname, password }
2. Server → 200 OK { token, role, userId, fullname, loginname }
3. Client stores token in localStorage as 'cd_token'
4. Client → Any protected endpoint with header:
          Authorization: Bearer <token>
5. Server validates JWT → allows or rejects (401)
```

---

## 📁 Project Structure

```
clean-drop-ai/
├── database/
│   ├── schema.sql          ← Create all tables
│   └── data.sql            ← Seed data (admin, customers, products, FAQs)
│
├── backend/
│   ├── pom.xml             ← Maven dependencies
│   └── src/main/
│       ├── java/com/cleandrop/
│       │   ├── CleanDropApplication.java
│       │   ├── config/     ← SecurityConfig (JWT + CORS)
│       │   ├── security/   ← JwtUtil, JwtAuthFilter
│       │   ├── model/      ← Admin, Customer, Product, Order, Payment, Chatbot
│       │   ├── dto/        ← LoginRequest/Response, RegisterRequest, etc.
│       │   ├── repository/ ← JPA Repositories
│       │   ├── service/    ← AuthService, ProductService, OrderService, etc.
│       │   ├── controller/ ← REST Controllers
│       │   └── exception/  ← GlobalExceptionHandler, custom exceptions
│       └── resources/
│           └── application.properties
│
└── frontend/
    ├── index.html          ← Landing page
    ├── css/style.css       ← Global design system
    ├── js/
    │   ├── api.js          ← Centralised API layer (fetch + JWT)
    │   └── utils.js        ← Auth helpers, toast, navbar, chatbot widget
    └── pages/
        ├── login.html          ← Login & Register (tabbed)
        ├── dashboard.html      ← Stats + recent orders
        ├── products.html       ← Product catalog (search, filter, order)
        ├── admin-orders.html   ← Admin: manage all orders
        ├── my-orders.html      ← Customer: my orders + pay
        ├── admin-payments.html ← Admin: all payments
        ├── my-payments.html    ← Customer: my payment history
        ├── admin-customers.html← Admin: all customers
        ├── admin-chatbot.html  ← Admin: manage FAQ entries
        └── profile.html        ← Profile view & edit
```

---

## 🧪 Testing Instructions

### Manual Testing Flow

**Admin Flow:**
1. Login as `admin` / `admin123` (role: Admin)
2. Dashboard → see product/order/payment counts
3. Products → add a new product, edit it
4. Admin Orders → accept a pending order
5. Admin Payments → view payment records
6. Chatbot → add a new FAQ entry
7. Customers → view all registered customers

**Customer Flow:**
1. Register a new customer account
2. Login as `john_doe` / `customer123` (role: Customer)
3. Products → browse, search, filter, click "Order Now"
4. My Orders → see PENDING order, cancel it OR wait for admin to accept
5. When order is ACCEPTED → click "💳 Pay" → choose method → confirm
6. My Payments → see the payment record
7. Chatbot → ask "How do I cancel my order?"

### API Testing (Postman/cURL)
```bash
# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"role":"ADMIN","loginname":"admin","password":"admin123"}'

# Get products (public)
curl http://localhost:8080/api/products

# Get all orders (admin) – replace TOKEN with JWT from login
curl http://localhost:8080/api/orders \
  -H "Authorization: Bearer TOKEN"
```
