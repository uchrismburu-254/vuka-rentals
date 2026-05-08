package com.example.vukacarrental.utils

import android.util.Base64
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DarajaUtils {

    fun getTimestamp(): String {
        val sdf = SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault())
        return sdf.format(Date())
    }

    fun getPassword(shortCode: String, passkey: String, timestamp: String): String {
        val str = shortCode + passkey + timestamp
        return Base64.encodeToString(str.toByteArray(), Base64.NO_WRAP)
    }
    
    fun getAuthHeader(consumerKey: String, consumerSecret: String): String {
        val str = "$consumerKey:$consumerSecret"
        return "Basic " + Base64.encodeToString(str.toByteArray(), Base64.NO_WRAP)
    }
}
