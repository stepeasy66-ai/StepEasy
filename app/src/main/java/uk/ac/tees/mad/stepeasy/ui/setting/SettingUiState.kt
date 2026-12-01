package uk.ac.tees.mad.stepeasy.ui.setting

data class SettingUiState(
    val userEmail : String = "" ,
    val lastLogin : String = "" ,
    val isLoading : Boolean = false ,
    val isResetting : Boolean = false ,
    val isSignOutSuccess : Boolean = false ,
    val error : String? = null
)