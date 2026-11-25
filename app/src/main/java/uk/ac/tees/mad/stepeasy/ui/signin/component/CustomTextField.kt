package uk.ac.tees.mad.stepeasy.ui.signin.component

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier ,
    value : String ,
    onValueChange:(String)-> Unit ,
    label : String ,
    placeholder : String ,
    icon : ImageVector
){
    OutlinedTextField(
        value = value ,
        onValueChange = onValueChange ,
        trailingIcon = {
            Icon(
                imageVector = icon ,
                contentDescription = "trailing icon"
            )
        },
        label = {
            Text(
                text = label
            )
        } ,
        placeholder = {
            Text(
                text = placeholder
            )
        },
        singleLine = true,
        maxLines = 1,
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
    )
}