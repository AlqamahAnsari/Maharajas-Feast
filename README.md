![Screenshot_20250814-232004_maharajasfeast](https://github.com/user-attachments/assets/011e12a8-c347-4229-b288-b0bcf78e67d4)# Maharaja's Feast – Food Delivery App

A **Food Delivery Android App** built using **Java** and **XML** in **Android Studio**.  
This app allows users to browse restaurants, view menus, add items to their cart, and place orders.  
It is designed with clean UI components and scalable architecture, making it a strong foundation for real-world food delivery systems.


## Features

- **User Authentication** – Sign up & login functionality  
- **Restaurant Listing** – Browse available restaurants & cuisines  
- **Menu Display** – View menu items with prices & images  
- **Cart Management** – Add/remove items, view cart total  
- **Order Placement** – Place and confirm food orders  
- **Notifications** – Get order updates (Firebase or local)  
- **User Profile** – Manage account & view past orders  


## Tech Stack

- **Frontend (UI):** XML (Layouts, Material Design)  
- **Backend (Logic):** Java (Activities, Fragments, Adapters, Models)  
- **Database:**  
  - Local: SQLite / Room  
  - Remote (optional): Firebase Firestore / Realtime Database  
- **Networking:** Retrofit / Volley (if APIs used)  
- **Image Loading:** Glide / Picasso  
- **Push Notifications:** Firebase Cloud Messaging  


## Project Structure

```
FoodDeliveryApp/
│
├── activities/       # LoginActivity, HomeActivity, CartActivity
├── adapters/         # RecyclerView Adapters
├── models/           # User, Restaurant, MenuItem, Order
├── utils/            # Helpers (validation, constants)
├── database/         # SQLite/Room Database classes
└── res/layout/       # XML UI layouts
```

---

## Installation & Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/AlqamahAnsari/Maharajas-Feast.git
   ```
2. Open in **Android Studio**.  
3. Sync Gradle dependencies.  
4. Run the app on an **emulator** or a **physical Android device**.  

---

## Screenshots

| Login Screen | Home Screen | Cart Screen |
|--------------|-------------|-------------|
| ![Login](screenshots/login.png) | ![Home](https://github.com/user-attachments/assets/403bae7e-124e-4e7f-8a65-994c85fc9ad7)| ![Cart](screenshots/cart.png) |

---

## Future Enhancements

- Google Maps integration for delivery tracking  
- Payment Gateway (Stripe / Razorpay)  
- Ratings & Reviews for restaurants  
- AI-based food recommendations  


## License

This project is licensed under the **MIT License** – feel free to use and modify it.

## Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss your ideas.  
