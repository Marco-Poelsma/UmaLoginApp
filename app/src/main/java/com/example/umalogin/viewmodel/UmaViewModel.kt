package com.example.umalogin.viewmodel

import android.util.Patterns
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.MutableLiveData
import com.example.umalogin.model.User

class UmaViewModel {
    val users: MutableList<User> = mutableListOf();
    val windowSize = calculateWindowSizeClass(this)

    private val _hasAcceptedTC = MutableLiveData<Boolean>(false)
    val hasAcceptedTC = _hasAcceptedTC

    fun toggleTC() {
        _hasAcceptedTC.value = _hasAcceptedTC.value == false
    }

    fun addUser(
        name: String
        , surname: String
        , dob: Int
        , email: String
        , tel: String
        , username: String
        , password: String
        , passwordConfirmation: String) {
        if (password != passwordConfirmation) return
        for ((_, _, _, email1, tel1, username1) in users) {
            if (email == email1 || tel == tel1 || username == username1) {
                return;
            }
        }
        users.add(User(
            name
            , surname
            , dob
            , email
            , tel
            , username
            , password
        ))
    }

    fun validateName(n: String): Boolean {
        // Source - https://stackoverflow.com/a/61322656
        // Posted by IR42, modified by community. See post 'Timeline' for change history
        // Retrieved 2026-12-10, License - CC BY-SA 4.0
        fun String.onlyLetters() = all { it.isLetter() }

        // only letters
        return n.onlyLetters();
    }

    fun validateEmail(e: String): Boolean {
        return (e.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(e).matches())
    }

    fun validatePhone(n: String): Boolean {
        return (n.isNotEmpty() && Patterns.PHONE.matcher(n).matches())
    }
}