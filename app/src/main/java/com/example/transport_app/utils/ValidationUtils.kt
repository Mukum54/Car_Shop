package com.example.transport_app.utils

import android.util.Patterns

object ValidationUtils {
    private val PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[A-Z]).{8,}$".toRegex()
    
    // Cameroon Phone Formats: +2376XXXXXXXX, 6XXXXXXXX, 2376XXXXXXXX
    private val CAMEROON_PHONE_PATTERN = "^(\\+237|237)?6[25-9][0-9]{7}$".toRegex()

    fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.matches(PASSWORD_PATTERN)
    }

    fun isValidCameroonPhone(phone: String): Boolean {
        return phone.matches(CAMEROON_PHONE_PATTERN)
    }
}
