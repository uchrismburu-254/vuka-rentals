# Vuka Car Rental

Vuka is a modern Car Rental Android application built with Jetpack Compose, following the MVVM architecture. It includes a hybrid fleet management system and M-Pesa integration.

## Features
- **Browse Fleet**: View available cars with detailed descriptions and images.
- **Booking Management**: Users can book cars, and admins can manage the fleet.
- **M-Pesa Integration**: Integrated with Safaricom Daraja API for STK Push payments.
- **Firebase Auth**: Secure user registration and login.
- **Real-time Updates**: Uses Kotlin Coroutines and Flow for a responsive UI.

## Tech Stack
- **UI**: Jetpack Compose / ViewBinding
- **Networking**: Retrofit & OkHttp
- **Database/Auth**: Firebase
- **Images**: Coil
- **Backend Reference**: Django (Python)

## Setup
1. Clone the repository.
2. Add your `google-services.json` to the `app/` directory.
3. Update `Constants.kt` with your Daraja API credentials and Backend URL.
4. Run the app on an Android emulator or physical device.

---
Developed by [uchrismburu-254](https://github.com/uchrismburu-254)
