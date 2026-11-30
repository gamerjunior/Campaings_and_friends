package com.example.campaingsandfriends.ui.components


import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.campaingsandfriends.R

@Composable
fun BotonBorrar(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
){
    IconButton(
        modifier = modifier,
        onClick = onClick
    ){
        Icon(
            painter = painterResource(id = R.drawable.baseline_delete_24),
            contentDescription = "Borrar"
        )
    }
}