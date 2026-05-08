package com.example.vukacarrental.utils

object Constants {
    /** 
     * IMPORTANT FOR 404 FIX:
     * - Use "http://10.0.2.2:8000/" if your Django server is running on your computer and you use the Android Emulator.
     * - Use your computer's IP (e.g., "http://192.168.1.5:8000/") if using a real phone on the same Wifi.
     * - Use your live URL (e.g., "https://vuka-api.herokuapp.com/") for production.
     */
    const val BASE_URL = "http://10.0.2.2:8000/" 
    
    // Daraja / M-Pesa Configuration for uchrismburu@gmail.com
    const val BUSINESS_SHORT_CODE = "174379" // Default Sandbox Shortcode
    const val PASSKEY = "bfb279f9aa9bdbcf158e97dd71a467cd2e0c893059b10f78e6b72ada1ed2c919" // Standard Sandbox Passkey

    const val ADMIN_EMAIL = "uchrismburu@gmail.com"

    const val DARAJA_BASE_URL = "https://sandbox.safaricom.co.ke/"
    
    // For Sandbox testing, you get these from Daraja Portal (Test Credentials)
    const val CONSUMER_KEY = "XhxO5aHUkF24mb3NYcO9gareoSghpyiNqgetrdoRjqwWpZ6G"
    const val CONSUMER_SECRET = "ldZGplxtdJLg6eMXbaTiJAtLqWqOIIHusfzW9OEbldzdOetCIPOQsU1HRWZ5YLzC"
    const val CALLBACK_URL = "https://mydomain.com/path"
}
