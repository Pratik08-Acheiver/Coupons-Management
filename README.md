📌 Overview

This project implements a RESTful Coupons Management API for an e-commerce platform using Spring Boot, JPA, and MySQL.
The system supports multiple coupon types and is designed for extensibility, clean logic, and interview-readiness.

Focus: Correct coupon logic, edge cases, and extensibility rather than implementing every possible scenario.

🎯 Objective

Manage and apply discount coupons on a shopping cart

Support multiple coupon types: Cart-wise, Product-wise, BxGy (Buy X Get Y)

Ensure future coupon types can be added easily

Handle edge cases and validations (expiry, thresholds)

Clearly document assumptions and limitations

🧩 Supported Coupon Types
1️⃣ Cart-wise Coupon

Applies a percentage discount to the entire cart if the total amount exceeds a threshold.

Example

Condition: Cart total > ₹100

Discount: 10% on total cart value

2️⃣ Product-wise Coupon

Applies a discount only to specific products in the cart.

Example

Product A → 20% discount

Only Product A’s price is reduced

3️⃣ BxGy Coupon (Buy X Get Y Free)

Allows users to buy a set of products and get another set free, with repetition limit.

Example

Buy 2 from [X, Y]

Get 1 from [A, B]

Repetition Limit = 2


🔁 Coupon Evaluation Flow

Validate coupon exists and is active

Check coupon is not expired

Validate coupon-specific conditions

Calculate discount using Strategy Pattern

Apply discount to cart and return totals

🔌 API Endpoints
Coupon Management (CRUD)
Method	Endpoint	Description
POST	/coupons	Create coupon
GET	/coupons	List all coupons
GET	/coupons/{id}	Get coupon by ID
PUT	/coupons/{id}	Update coupon
DELETE	/coupons/{id}	Delete coupon
Coupon Application
Method	Endpoint	Description
POST	/coupons/apply/{id}	Apply a coupon to a cart
🧠 Coupon Logic (Strategy Pattern)
✅ Cart-wise

Check if cart total > threshold

Apply percentage discount on total

✅ Product-wise

Check if target product exists in cart

Apply discount only to that product’s price

✅ BxGy

Count eligible buy products

Count eligible get products

Apply coupon min(buyQty, getQty, repetitionLimit) times

Cheapest eligible get items become free

📌 Implemented Cases

Cart-wise with threshold

Product-wise on single product

BxGy with repetition limit

Coupon expiry validation

Correct discount calculation

🚧 Considered But Not Implemented

Coupon stacking / priorities

Category-based coupons

User-specific coupons

Maximum discount cap

Tax/shipping adjustments

These are documented in README for completeness, interview-friendly.

⚠️Assumptions

Only one coupon applied at a time

Prices are pre-tax and fixed

Cart is validated before applying coupon

Coupons are independent

No concurrency issues considered

❌ Limitations

No inventory validation

No coupon stacking

No concurrency handling

Simple JSON mapping (can enhance using JPA @Convert)
