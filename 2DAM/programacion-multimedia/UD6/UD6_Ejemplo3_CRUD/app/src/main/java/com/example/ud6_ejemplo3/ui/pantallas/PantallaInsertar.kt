package com.example.ud6_ejemplo3.ui.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ud6_ejemplo3.R
import com.example.ud6_ejemplo3.modelo.Trabajador

@Composable
fun PantallaInsertar(
    onInsertarPulsado: (Trabajador) -> Unit,
    modifier: Modifier = Modifier
){
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Spacer(Modifier.height(16.dp))

        TextField(
            value = nombre,
            label =  { Text(text = stringResource(R.string.nombre)) },
            onValueChange = {nombre = it}
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = apellidos,
            label =  { Text(text = stringResource(R.string.apellidos)) },
            onValueChange = {apellidos = it}
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = email,
            label =  { Text(text = stringResource(R.string.email)) },
            onValueChange = {email = it}
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val trabajador = Trabajador(nombre = nombre, apellidos = apellidos, email = email)
                onInsertarPulsado(trabajador)
            }) {
            Text(text = stringResource(R.string.insertar))
        }
    }
}