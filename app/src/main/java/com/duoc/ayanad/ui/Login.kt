package com.duoc.ayanad.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.ayanad.viewmodel.LoginViewModel

@Composable
fun Login(
    viewModel: LoginViewModel,
    onLoginExitoso: () -> Unit = {},
    onCrearCuenta: () -> Unit = {}
) {
    val form by viewModel.form.collectAsState()
    val errors by viewModel.errors.collectAsState()
    val loginExitoso by viewModel.loginExitoso.collectAsState()
    val errorLogin by viewModel.errorLogin.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(loginExitoso) {
        if (loginExitoso) onLoginExitoso()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TmFondo)
    ) {
        // Franja superior azul con el logo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .background(TmFondo),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(shape = RoundedCornerShape(24.dp), color = Color.Transparent) {
                    // Si existe res/drawable/logo_tecmundo.png se muestra el logo; si no, el texto
                    val logoId = remember {
                        context.resources.getIdentifier("logo_tecmundo", "drawable", context.packageName)
                    }
                    if (logoId != 0) {
                        Image(
                            painter = painterResource(id = logoId),
                            contentDescription = "Logo TecMundo",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .padding(24.dp)
                                .width(220.dp)
                                .heightIn(max = 120.dp)
                        )
                    } else {
                        Text(
                            text = "TECMUNDO",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 32.dp, vertical = 24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Productores y aplicadores", color = TmTextoSec)
            }
        }

        // Formulario
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = form.usuario,
                onValueChange = { viewModel.onUsuarioChange(it) },
                label = { Text("Correo o RUT") },
                isError = errors.usuario != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )
            if (errors.usuario != null) {
                Text(text = errors.usuario!!, color = TmRojo, fontSize = 12.sp)
            }

            OutlinedTextField(
                value = form.password,
                onValueChange = { viewModel.onPasswordChange(it) },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                isError = errors.password != null,
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )
            if (errors.password != null) {
                Text(text = errors.password!!, color = TmRojo, fontSize = 12.sp)
            }

            errorLogin?.let {
                Text(text = it, color = TmRojo, fontSize = 12.sp, modifier = Modifier.padding(bottom = 8.dp))
            }

            Button(
                onClick = { viewModel.submit() },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TmAzul)
            ) {
                Text("Login", color = Color.White, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("o")

            TextButton(onClick = onCrearCuenta) {
                Text("Crear una cuenta", color = TmAzul)
            }
        }
    }
}