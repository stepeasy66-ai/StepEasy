package uk.ac.tees.mad.stepeasy.ui.signup

import uk.ac.tees.mad.stepeasy.ui.signin.isValidEmail

data class SignUpUiState(
    val isLoading : Boolean = false ,
    val error :String? = null ,
    val email : String = "" ,
    val password : String = "" ,
    val confirmPassword : String = "" ,
    val isSignUpSuccess : Boolean = false
){
    val canSubmit : Boolean
        get() = !isLoading && isValidEmail(email) && password.length >=8 && password == confirmPassword
}