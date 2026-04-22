package com.bradox.trial.ui.screens.authentication.forgotpassword

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.bradox.trial.ui.theme.TrialTheme
import com.bradox.trial.ui.theme.green_color
import com.bradox.trial.ui.theme.primary
import com.bradox.trial.ui.screens.navigation.ROUTES

@Composable
fun ForgotScreen(navController: NavController, modifier: Modifier = Modifier) {
    var emailInput by remember { mutableStateOf(TextFieldValue("")) }
    var numberInput by remember { mutableStateOf(TextFieldValue("")) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Email input
        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            label = { Text("Email") },
            modifier = Modifier.padding(vertical = 8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = primary,
                focusedBorderColor = green_color,
            ),
            shape = RoundedCornerShape(32.dp),
        )

        // Code sent via email
        Text(
            text = "Code sent to your email",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = "Please check your email for the code",
            style = MaterialTheme.typography.bodyLarge,
        )

        OutlinedTextField(
            value = numberInput,
            onValueChange = { numberInput = it },
            label = { Text("Code") },
            modifier = Modifier.padding(vertical = 8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = primary,
                focusedBorderColor = green_color,
            ),
            shape = RoundedCornerShape(32.dp),
        )

        // back to log in once changed password
        OutlinedButton(
            onClick = { navController.navigate(ROUTES.login.name) },
            modifier = Modifier.width(280.dp),
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(1.dp, green_color),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = green_color)
        ) {
            Text(
                text = "Return to Login"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ForgotScreenPreview() {
    TrialTheme {
        ForgotScreen(navController = rememberNavController())
    }
}
