package uk.ac.tees.mad.stepeasy.utils

import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException

fun mapAuthError(error : Throwable): String{
    return when(error){
        is FirebaseAuthInvalidCredentialsException -> "Invalid Email or Password"
        is FirebaseAuthInvalidUserException -> "User Does not exist"
        is FirebaseAuthUserCollisionException -> "User Already Exist"
        is FirebaseAuthException -> error.message ?: "Unknown Error"
        else -> "some thing went wrong please try again"
    }
}


fun getStartOfLast7Days(): Long {
    return System.currentTimeMillis() - (6 * 24 * 60 * 60 * 1000)
}

