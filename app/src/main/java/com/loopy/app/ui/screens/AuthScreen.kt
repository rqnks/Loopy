package com.loopy.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.loopy.app.data.db.AuthRepository
import com.loopy.app.data.db.AuthResult
import com.loopy.app.ui.components.GhostTextButton
import com.loopy.app.ui.components.LoopyIconButton
import com.loopy.app.ui.components.LoopyLogoSmall
import com.loopy.app.ui.components.LoopyOutlinedField
import com.loopy.app.ui.components.LoopyTabs
import com.loopy.app.ui.components.PrimaryButton
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.state.AuthMode
import kotlinx.coroutines.launch

@Composable
fun AuthScreen(
    initialMode: AuthMode,
    repository: AuthRepository,
    onBack: () -> Unit,
    onAuthenticated: (fullName: String, email: String) -> Unit
) {
    var mode by remember { mutableStateOf(initialMode) }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var acceptedTerms by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(true) }
    var attempted by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var authError by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val isRegister = mode == AuthMode.REGISTER
    val emailValid = email.contains("@") && email.substringAfter("@").contains(".")
    val passwordValid = password.length >= 4
    val nameValid = firstName.isNotBlank() && lastName.isNotBlank()
    val confirmValid = !isRegister || confirmPassword == password
    val termsValid = !isRegister || acceptedTerms

    fun switchMode(newMode: AuthMode) {
        mode = newMode
        attempted = false
        authError = null
        password = ""
        confirmPassword = ""
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                LoopyIconButton(
                    icon = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Nazad",
                    onClick = onBack
                )
                LoopyLogoSmall()
                Spacer(Modifier.width(42.dp))
            }
        }

        item {
            Spacer(Modifier.height(28.dp))
            Text(
                text = if (isRegister) "Osjećaj se kao kod kuće." else "Dobrodošao nazad.",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (isRegister) {
                    "Pridruži se loopy zajednici i otkrij modu koja ima novu priču."
                } else {
                    "Prijavi se i nastavi tamo gdje si stao."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(22.dp))
            LoopyTabs(
                items = listOf("Prijava", "Registracija"),
                selectedIndex = if (isRegister) 1 else 0,
                onSelect = { index ->
                    switchMode(if (index == 0) AuthMode.LOGIN else AuthMode.REGISTER)
                }
            )
        }

        if (isRegister) {
            item {
                Spacer(Modifier.height(22.dp))
                LoopyOutlinedField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    label = "Ime",
                    placeholder = "Tvoje ime",
                    leadingIcon = Icons.Outlined.Person,
                    error = if (attempted && firstName.isBlank()) "Unesi ime." else null
                )
                Spacer(Modifier.height(12.dp))
                LoopyOutlinedField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    label = "Prezime",
                    placeholder = "Tvoje prezime",
                    leadingIcon = Icons.Outlined.Person,
                    error = if (attempted && lastName.isBlank()) "Unesi prezime." else null
                )
            }
        }

        item {
            Spacer(Modifier.height(12.dp))
            LoopyOutlinedField(
                value = email,
                onValueChange = { email = it },
                label = "Email adresa",
                placeholder = "ime@primjer.ba",
                leadingIcon = Icons.Outlined.Email,
                keyboardType = KeyboardType.Email,
                error = if (attempted && !emailValid) "Unesi ispravnu email adresu." else null
            )
            Spacer(Modifier.height(12.dp))
            LoopyOutlinedField(
                value = password,
                onValueChange = { password = it },
                label = "Lozinka",
                placeholder = "Najmanje 4 znaka",
                leadingIcon = Icons.Outlined.Lock,
                isPassword = true,
                keyboardType = KeyboardType.Password,
                error = if (attempted && !passwordValid) "Lozinka mora imati najmanje 4 znaka." else null
            )
            if (isRegister) {
                Spacer(Modifier.height(12.dp))
                LoopyOutlinedField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = "Potvrdi lozinku",
                    placeholder = "Ponovi lozinku",
                    leadingIcon = Icons.Outlined.Lock,
                    isPassword = true,
                    keyboardType = KeyboardType.Password,
                    error = if (attempted && !confirmValid) "Lozinke se ne poklapaju." else null
                )
            }
        }

        item {
            Spacer(Modifier.height(14.dp))
            if (isRegister) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .loopyClickable { acceptedTerms = !acceptedTerms }
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = acceptedTerms,
                        onCheckedChange = { acceptedTerms = it }
                    )
                    Text(
                        text = "Prihvatam uslove korištenja i politiku privatnosti.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                AnimatedVisibility(
                    visible = attempted && !termsValid,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Text(
                        text = "Potrebno je prihvatiti uslove korištenja.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = rememberMe,
                        onCheckedChange = { rememberMe = it }
                    )
                    Text(
                        text = "Zapamti me",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    GhostTextButton(
                        text = "Zaboravljena lozinka?",
                        onClick = { showResetDialog = true }
                    )
                }
            }
        }

        item {
            Spacer(Modifier.height(18.dp))
            if (authError != null) {
                Text(
                    text = authError.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp)
                )
            }
            PrimaryButton(
                text = when {
                    isLoading -> "Molimo sačekaj..."
                    isRegister -> "Napravi račun"
                    else -> "Prijavi se"
                },
                enabled = !isLoading,
                onClick = {
                    attempted = true
                    authError = null
                    val canSubmit = emailValid &&
                        passwordValid &&
                        (!isRegister || (nameValid && confirmValid && acceptedTerms))
                    if (canSubmit) {
                        scope.launch {
                            isLoading = true
                            val result = try {
                                if (isRegister) {
                                    repository.register(firstName, lastName, email, password)
                                } else {
                                    repository.login(email, password, rememberMe)
                                }
                            } catch (e: Exception) {
                                AuthResult.Failure("Došlo je do greške s bazom podataka. Pokušaj ponovo.")
                            }
                            isLoading = false
                            when (result) {
                                is AuthResult.Success ->
                                    onAuthenticated(result.fullName, result.email)
                                is AuthResult.Failure ->
                                    authError = result.message
                            }
                        }
                    }
                }
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Tvoji podaci su sigurni i nikada ih ne dijelimo bez tvog pristanka.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        item {
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isRegister) "Već imaš račun?" else "Nemaš račun?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                GhostTextButton(
                    text = if (isRegister) "Prijavi se" else "Registruj se",
                    onClick = {
                        switchMode(if (isRegister) AuthMode.LOGIN else AuthMode.REGISTER)
                    }
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    text = "Reset lozinke",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = "Poslat ćemo ti upute za reset lozinke na upisanu email adresu. Provjeri i spam folder.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("U redu")
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(24.dp)
        )
    }
}
