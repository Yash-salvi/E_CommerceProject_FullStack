Shopify – Full-Stack Multi-Vendor E-Commerce Platform

Shopify is a full-stack multi-vendor e-commerce platform developed using React.js and Java Spring Boot. The platform provides separate role-based functionality for Buyers, Sellers, and Admins, allowing users to discover products, manage products, and securely complete online purchases.

The project focuses on implementing real-world e-commerce features such as secure authentication, role-based authorization, product management, product search and filtering, favorites, and online payment integration using Razorpay.

## 🚀 Features

### 👤 Buyer
- User registration and login
- Secure authentication and authorization
- Profile management
- Browse available products
- Search products
- Filter products
- View product details
- Add products to favorites/wishlist
- Purchase products
- Online payment using Razorpay
- Manage personal account information

### 🏪 Seller
- Seller registration and login
- Seller profile management
- Add new products
- Update product details
- Delete products
- Manage listed products
- View and manage seller's product catalog

### 🛡️ Admin
- Secure admin authentication
- Role-based access control
- Manage users
- Manage products
- Monitor and control platform data
- Perform administrative product operations

## 🛠️ Technologies Used

### Frontend
- React.js
- HTML5
- CSS3
- JavaScript
- REST API Integration

### Backend
- Java
- Spring Boot
- Spring Security
- JPA
- Hibernate
- RESTful APIs

### Database
- SQL
- MySQL

### Payment
- Razorpay Payment Gateway

### Development Tools
- Git
- GitHub
- Maven
- Postman
- VS Code / IntelliJ IDEA

## 🏗️ Project Architecture

The application follows a client-server architecture:

React.js Frontend
        ↓
REST APIs
        ↓
Spring Boot Backend
        ↓
Spring Security
        ↓
JPA / Hibernate
        ↓
MySQL Database

Payment Flow:

Buyer
  ↓
React Frontend
  ↓
Spring Boot Backend
  ↓
Razorpay
  ↓
Payment Processing
  ↓
Order / Payment Confirmation

## 🔐 Authentication & Security

The application uses Spring Security to implement:

- User authentication
- Role-based authorization
- Protected API endpoints
- Access control based on user roles
- Secure handling of application resources

The three major roles are:

- BUYER
- SELLER
- ADMIN

Each role has access only to the functionality permitted for that role.

## 🛒 Product Management

Sellers can manage their products through complete CRUD operations:

- Create product
- Read product
- Update product
- Delete product

Buyers can:

- Search products
- Filter products
- View product information
- Add products to favorites
- Purchase products

## 💳 Razorpay Payment Integration

Razorpay is integrated into the application to provide online payment functionality.

The payment flow includes:

1. Buyer selects a product.
2. Buyer initiates the purchase.
3. Backend creates the payment/order request.
4. Razorpay payment interface is opened.
5. Buyer completes the payment.
6. Payment response is processed by the application.
7. Purchase/payment status is handled by the backend.

## 🔎 Product Search & Filtering

The platform provides product discovery functionality including:

- Product search
- Category-based filtering
- Price-based filtering
- Other product attributes
- Dynamic product listing

These features allow buyers to quickly find relevant products.

## 📁 Project Structure

Shopify/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── ...
│   ├── package.json
│   └── ...
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── ...
│   │       └── resources/
│   ├── pom.xml
│   └── ...
│
├── .gitignore
└── README.md

## ⚙️ Installation & Setup

### Prerequisites

Make sure the following are installed:

- Java 17 or compatible Java version
- Node.js
- npm
- MySQL
- Maven
- Git

## 🔧 Backend Setup

Clone the repository:

git clone https://github.com/YOUR_USERNAME/Shopify.git

Navigate to the backend:

cd Shopify/backend

Configure your MySQL database in the Spring Boot configuration.

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/shopify
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

Configure your Razorpay credentials using environment variables or local configuration.

Do not upload real credentials to GitHub.

Run the backend:

mvn spring-boot:run

The backend will start on:

http://localhost:8080

## 💻 Frontend Setup

Open another terminal and navigate to the frontend:

cd Shopify/frontend

Install dependencies:

npm install

Start the React application:

npm start

The frontend will generally run on:

http://localhost:3000

## 🔑 Environment Variables

For security, sensitive information such as database passwords, Razorpay credentials, and JWT secrets should not be committed to GitHub.

Example:

RAZORPAY_KEY_ID=your_key_id
RAZORPAY_KEY_SECRET=your_key_secret
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your_secret

Use your local environment configuration when running the project.

## 🔄 Application Workflow

### Buyer Workflow

Register/Login
     ↓
Browse Products
     ↓
Search / Filter
     ↓
View Product
     ↓
Add to Favorites
     ↓
Purchase Product
     ↓
Razorpay Payment
     ↓
Payment Confirmation

### Seller Workflow

Register/Login
     ↓
Seller Dashboard
     ↓
Add Product
     ↓
Manage Products
     ↓
Update / Delete Product

### Admin Workflow

Admin Login
     ↓
Admin Dashboard
     ↓
Manage Users
     ↓
Manage Products
     ↓
Platform Administration

## 📸 Screenshots

Add screenshots of your application here.

Example:

### Home Page

![Home Page](screenshots/home.png)

### Product Listing

![Product Listing](screenshots/products.png)

### Product Details

![Product Details](screenshots/product-details.png)

### Seller Dashboard

![Seller Dashboard](screenshots/seller-dashboard.png)

### Payment

![Payment](screenshots/payment.png)

## 🎯 Key Highlights

- Full-stack application using React.js and Spring Boot
- Multi-role architecture with Buyer, Seller, and Admin
- Secure authentication and role-based authorization
- RESTful API architecture
- Product CRUD operations
- Product search and filtering
- Favorites/Wishlist functionality
- MySQL database integration
- JPA/Hibernate ORM
- Razorpay payment gateway integration
- Responsive user interface
- Separation of frontend and backend

## 🚀 Future Enhancements

Some potential improvements include:

- Shopping cart functionality
- Order history and tracking
- Product reviews and ratings
- Seller analytics dashboard
- Email notifications
- Inventory/stock management
- Product image upload using cloud storage
- Advanced recommendation system
- Admin analytics dashboard
- Deployment using cloud services

## 👨‍💻 Developer

Developed by **Yash Salvi**

Full-Stack Developer | Java | Spring Boot | React.js | SQL

## 📄 License

This project is developed for educational and portfolio purposes.
