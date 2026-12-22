package com.example.newskmp.presentation.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import newskmp.shared.generated.resources.Res
import newskmp.shared.generated.resources.newsprint
import newskmp.shared.generated.resources.password_eye
import org.jetbrains.compose.resources.painterResource

private val Paper = Color(0xFFFFF8EF)
private val Ink = Color(0xFF25211F)
private val Brick = Color(0xFF963620)

@Composable
fun LoginScreen(
    onSubmit: (email: String, password: String) -> Unit,
    onSwitchMode: () -> Unit,
    modifier: Modifier = Modifier,
    registering: Boolean = false,
    isSubmitting: Boolean = false,
    errorMessage: String? = null
) {
    var email by rememberSaveable { mutableStateOf("") }

    // Keep the password in memory while this screen is open.
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    val canSubmit = email.isNotBlank() && password.isNotEmpty() && !isSubmitting

    // The button and the keyboard's Done action submit the same form.
    val submit: () -> Unit = {
        if (canSubmit) {
            focusManager.clearFocus()
            onSubmit(email.trim(), password)
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Paper,
        contentColor = Ink
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .imePadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 540.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // NewsTrend masthead
                Row(
                    modifier = Modifier.padding(
                        start = 22.dp,
                        top = 26.dp,
                        bottom = 14.dp
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(Brick)
                    )
                    Spacer(Modifier.width(9.dp))
                    Text(
                        text = "NewsTrend",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 22.dp),
                    color = Ink
                )

                Spacer(Modifier.height(14.dp))

                Image(
                    painter = painterResource(Res.drawable.newsprint),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 22.dp, vertical = 28.dp)
                ) {
                    Text(
                        text = if (registering) "Create an account" else "Welcome back",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 40.sp,
                        lineHeight = 44.sp
                    )

                    Text(
                        text = if (registering) "Use your email and a password of at least 6 characters." else "Sign in to read your edition.",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(Modifier.height(24.dp))

                    val fieldColors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Ink,
                        unfocusedTextColor = Ink,
                        focusedLabelColor = Brick,
                        unfocusedLabelColor = Ink,
                        focusedBorderColor = Brick,
                        unfocusedBorderColor = Ink,
                        focusedPlaceholderColor = Color.DarkGray,
                        cursorColor = Brick
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Email address") },
                        placeholder = { Text("name@example.com") },
                        singleLine = true,
                        enabled = !isSubmitting,
                        colors = fieldColors,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = {
                                focusManager.moveFocus(FocusDirection.Next)
                            }
                        )
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Password") },
                        singleLine = true,
                        enabled = !isSubmitting,
                        colors = fieldColors,
                        visualTransformation = if (showPassword) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { showPassword = !showPassword },
                                enabled = !isSubmitting
                            ) {
                                Icon(
                                    painter = painterResource(Res.drawable.password_eye),
                                    contentDescription = if (showPassword) {
                                        "Hide password"
                                    } else {
                                        "Show password"
                                    },
                                    tint = Ink
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { submit() }
                        )
                    )

                    if (!errorMessage.isNullOrBlank()) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = errorMessage,
                            color = Brick,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    Button(
                        onClick = submit,
                        enabled = canSubmit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp),
                        shape = RoundedCornerShape(5.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Brick,
                            contentColor = Color.White,
                            disabledContainerColor = Brick.copy(alpha = 0.55f),
                            disabledContentColor = Color.White
                        )
                    ) {
                        Text(
                            when {
                                registering && isSubmitting -> "Creating account…"
                                registering -> "Create account"
                                isSubmitting -> "Signing in…"
                                else -> "Sign in"
                            }
                        )
                    }

                    TextButton(
                        onClick = onSwitchMode,
                        enabled = !isSubmitting,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            text = if (registering) "Already have an account? Sign in"
                            else "New to NewsTrend? Create an account",
                            color = Brick
                        )
                    }
                }
            }
        }
    }
}