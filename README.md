# E-commerce Platform (PedidosYa-style)

## 📌 Objective
This exercise aims to design and implement a **basic e-commerce platform** similar to PedidosYa, Rappi, UberEats, or another proposed by you.  
The system should allow users to **browse, search, and order** products or services online while integrating basic functionalities for managing merchants, orders, and customers.

---

## 🛠 Tools & Requirements
- **Java**
- **Spark Java**
- **SQL2o**
- **MySQL** (or compatible database engine)
- **MVC architecture**
- REST endpoints for all main functionalities
- Optional: Velocity templates for UI rendering

---

## 🗄 Database Model (Suggested)

**MERCHANT**
| Field    | Type     | Description                  |
|----------|----------|------------------------------|
| id       | PK, int  | Unique merchant identifier   |
| name     | varchar  | Merchant name                |
| address  | varchar  | Merchant address             |
| category | varchar  | Type of business (e.g., food, retail) |

**PRODUCT**
| Field       | Type     | Description                        |
|-------------|----------|------------------------------------|
| id          | PK, int  | Unique product identifier          |
| name        | varchar  | Product name                       |
| price       | decimal  | Product price                      |
| merchant_id | FK, int  | Merchant offering the product      |

**CUSTOMER**
| Field   | Type     | Description                |
|---------|----------|----------------------------|
| id      | PK, int  | Unique customer identifier  |
| name    | varchar  | Customer full name          |
| email   | varchar  | Customer email              |

**ORDER**
| Field       | Type     | Description                          |
|-------------|----------|--------------------------------------|
| id          | PK, int  | Unique order identifier              |
| customer_id | FK, int  | Customer placing the order           |
| date        | datetime | Order creation date                  |
| status      | varchar  | Current status (pending, delivered)  |

**ORDER_ITEM**
| Field     | Type     | Description                          |
|-----------|----------|--------------------------------------|
| order_id  | FK, int  | Order reference                      |
| product_id| FK, int  | Product reference                    |
| quantity  | int      | Quantity ordered                     |

---

## 📋 Implemented Features
1. **List all merchants**
2. **View products for a given merchant**
3. **Search products by name or category**
4. **Place an order for a single merchant**
5. **View orders by customer**
6. **Update order status** (e.g., from pending to delivered)

---

## 🚀 How to Run
1. **Clone the repository**
   ```bash
   git clone https://github.com/username/repo-name.git
