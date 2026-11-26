package uk.ac.tees.mad.stepeasy.ui.signin

import android.util.Patterns
import androidx.annotation.BoolRes

data class SignInUiState(
    val email : String = "" ,
    val password : String = "" ,
    val isLoading : Boolean = false ,
    val isLoginSuccess : Boolean = false ,
    val error : String? = null
){
    val canSubmit : Boolean
        get() = isValidEmail(email) &&  password.length>=8 && !isLoading
}


fun isValidEmail(email :String):Boolean{
    return Patterns.EMAIL_ADDRESS.matcher(email).matches()
}