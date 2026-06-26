package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlin.math.sin

// ==========================================
// 1. SPLASH SCREEN
// ==========================================
@Composable
fun SplashScreen(viewModel: FanRingsViewModel) {
    val infiniteTransition = rememberInfiniteTransition(label = "ring_glow")
    val ringScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val alphaGlow by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    LaunchedEffect(Unit) {
        delay(2500)
        viewModel.currentRootFlow = "onboarding"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            // Minimal Glowing Ring Icon using Canvas
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .drawBehind {
                        // Drawing soft outer glow
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(AppleBlue.copy(alpha = alphaGlow * 0.25f), Color.Transparent),
                                center = center,
                                radius = size.minDimension * 0.75f * ringScale
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(90.dp)) {
                    drawCircle(
                        color = AppleBlue.copy(alpha = 0.05f),
                        radius = size.minDimension / 2
                    )
                    // Ring outline representing connection/fandom ring
                    drawCircle(
                        brush = Brush.sweepGradient(
                            colors = listOf(AppleBlue, AppleTeal, AppleBlue)
                        ),
                        radius = size.minDimension / 2,
                        style = Stroke(width = 6.dp.toPx())
                    )
                    // Center core
                    drawCircle(
                        color = AppleBlue,
                        radius = 8.dp.toPx()
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "FanRings AI",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-1).sp,
                    fontFamily = FontFamily.SansSerif
                ),
                color = TextDark
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Where Fans and AI Connect",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = TextGray,
                    letterSpacing = 0.2.sp
                )
            )
        }

        // Mini clean loader at the bottom
        CircularProgressIndicator(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 64.dp)
                .size(24.dp),
            color = AppleBlue,
            strokeWidth = 2.dp
        )
    }
}

// ==========================================
// 2. ONBOARDING SCREEN
// ==========================================
@Composable
fun OnboardingScreen(viewModel: FanRingsViewModel) {
    val step = viewModel.onboardingIndex

    val title = when (step) {
        0 -> "Welcome to FanRings AI"
        1 -> "Chat with AI Companions"
        2 -> "Join the Fan Community"
        else -> "Stay Updated Always"
    }

    val subtitle = when (step) {
        0 -> "The premium AI-powered companion experience tailored exclusively for true fans who breathe movies, stars, and alternate universes."
        1 -> "Engage in highly conversational, lifelike text chats and immersive voice calls with intelligent, custom AI companions who share your passion."
        2 -> "Share theories, write alternate fanfictions, vote in critical fandom polls, and connect with like-minded ringfans worldwide."
        else -> "Receive real-time casting news, countdown cards for upcoming blockbusters, exclusive video insights, and unlock beautiful custom badges!"
    }

    val illustrativeEmoji = when (step) {
        0 -> "🪐"
        1 -> "💬"
        2 -> "👥"
        else -> "🔔"
    }

    val gradientStart = when (step) {
        0 -> 0xFFE3F2FD
        1 -> 0xFFE0F7FA
        2 -> 0xFFE8F5E9
        else -> 0xFFFCE4EC
    }

    val gradientEnd = when (step) {
        0 -> 0xFFBBDEFB
        1 -> 0xFFB2EBF2
        2 -> 0xFFC8E6C9
        else -> 0xFFF8BBD0
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top branding / skip button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Canvas(modifier = Modifier.size(16.dp)) {
                        drawCircle(
                            brush = Brush.linearGradient(listOf(AppleBlue, AppleTeal)),
                            radius = size.minDimension / 2
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "FanRings AI",
                        fontWeight = FontWeight.Bold,
                        color = TextDark,
                        fontSize = 14.sp
                    )
                }

                TextButton(
                    onClick = { viewModel.currentRootFlow = "auth" },
                    modifier = Modifier.testTag("skip_button")
                ) {
                    Text("Skip", color = TextGray, fontWeight = FontWeight.SemiBold)
                }
            }

            // Big Centered Decorative Illustration
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(240.dp)
                        .clip(RoundedCornerShape(32.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(gradientStart), Color(gradientEnd))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Floating Apple-inspired sphere drawing
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .drawBehind {
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        colors = listOf(PureWhite.copy(alpha = 0.8f), Color.Transparent),
                                        center = Offset(size.width * 0.3f, size.height * 0.3f),
                                        radius = size.minDimension * 0.6f
                                    )
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = illustrativeEmoji,
                            fontSize = 64.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Title
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp,
                        fontFamily = FontFamily.SansSerif
                    ),
                    color = TextDark,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Subtitle description
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = TextGray,
                        lineHeight = 24.sp
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }

            // Bottom Navigation Indicators & Buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Step Dots
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 32.dp)
                ) {
                    repeat(4) { idx ->
                        val active = idx == step
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .size(if (active) 16.dp else 8.dp, 8.dp)
                                .clip(CircleShape)
                                .background(if (active) AppleBlue else AppleMediumGray)
                        )
                    }
                }

                // Primary Blue Next Button
                Button(
                    onClick = {
                        if (step < 3) {
                            viewModel.onboardingIndex = step + 1
                        } else {
                            viewModel.currentRootFlow = "auth"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("onboarding_next"),
                    colors = ButtonDefaults.buttonColors(containerColor = AppleBlue),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (step < 3) "Continue" else "Get Started",
                        color = PureWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

// ==========================================
// 3. AUTH SCREEN (Login & Sign Up)
// ==========================================
@Composable
fun AuthScreen(viewModel: FanRingsViewModel) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val isSignUp = viewModel.isSignUpScreen

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Section
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 24.dp)
            ) {
                // Glow Dot Logo
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(AccentBlueSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🪐", fontSize = 28.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (isSignUp) "Create Account" else "Welcome Back",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = TextDark
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isSignUp) "Join FanRings AI and chat with companion stars!" else "Enter details to access your premium fandom companion.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextGray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Input Fields Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Email Field
                Column {
                    Text(
                        text = "Email Address",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextDark,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("rakesh@fanrings.ai", color = TextLightGray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("email_field"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AppleBlue,
                            unfocusedBorderColor = AppleMediumGray,
                            focusedContainerColor = AppleLightGray,
                            unfocusedContainerColor = AppleLightGray
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                // Password Field
                Column {
                    Text(
                        text = "Password",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextDark,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("••••••••", color = TextLightGray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("password_field"),
                        singleLine = true,
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                    contentDescription = "Toggle password visibility",
                                    tint = TextLightGray
                                )
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AppleBlue,
                            unfocusedBorderColor = AppleMediumGray,
                            focusedContainerColor = AppleLightGray,
                            unfocusedContainerColor = AppleLightGray
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                // Confirm Password Field (Only for Sign Up)
                if (isSignUp) {
                    Column {
                        Text(
                            text = "Confirm Password",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextDark,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            placeholder = { Text("••••••••", color = TextLightGray) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("confirm_password_field"),
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AppleBlue,
                                unfocusedBorderColor = AppleMediumGray,
                                focusedContainerColor = AppleLightGray,
                                unfocusedContainerColor = AppleLightGray
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }

                // Submit Button
                Button(
                    onClick = {
                        // Accept any login details and log user in successfully!
                        if (isSignUp) {
                            viewModel.userName = if (email.contains("@")) email.substringBefore("@") else "Rakesh"
                        }
                        viewModel.currentRootFlow = "main"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .height(50.dp)
                        .testTag("auth_submit"),
                    colors = ButtonDefaults.buttonColors(containerColor = AppleBlue),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (isSignUp) "Sign Up" else "Sign In",
                        color = PureWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }

            // Social Login Buttons Section
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "or connect with",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextLightGray
                )

                // Google Button
                OutlinedButton(
                    onClick = {
                        viewModel.currentRootFlow = "main"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("google_login"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, AppleMediumGray),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextDark)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text("🌐", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Continue with Google", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    }
                }

                // Apple Button
                OutlinedButton(
                    onClick = {
                        viewModel.currentRootFlow = "main"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("apple_login"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, AppleMediumGray),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextDark)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text("Continue with Apple", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Toggle Auth Mode
                TextButton(
                    onClick = { viewModel.isSignUpScreen = !isSignUp },
                    modifier = Modifier.testTag("toggle_auth_mode")
                ) {
                    Text(
                        text = if (isSignUp) "Already have an account? Sign In" else "New to FanRings? Create Account",
                        color = AppleBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

// ==========================================
// 4. HOME SCREEN
// ==========================================
@Composable
fun HomeScreen(viewModel: FanRingsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 32.dp)
    ) {
        // Sleek Top-level sticky-style header matching HTML px-6 pt-12 pb-4
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Pulse indicator logo representation from HTML
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Blue600),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .border(width = 2.dp, color = PureWhite.copy(alpha = 0.4f), shape = CircleShape)
                    )
                }
                Text(
                    text = "FanRings AI",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = TextDark
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Bell active notification button
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Slate50)
                        .border(width = 1.dp, color = Slate100, shape = CircleShape)
                        .clickable { viewModel.navigateToDetail("notifications") },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "Notifications",
                        tint = Slate500,
                        modifier = Modifier.size(20.dp)
                    )
                    // Active badge
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 9.dp, end = 9.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(Red500)
                    )
                }
                // Avatar circle
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Slate100)
                        .border(width = 1.dp, color = Slate200, shape = CircleShape)
                ) {
                    Text(
                        text = "👤",
                        fontSize = 14.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }

        // Welcome back greeting section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "WELCOME BACK",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = Slate400
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Good Morning, ${viewModel.userName} 👋",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-1).sp
                ),
                color = TextDark
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // High-fidelity Streak Card: Slate50 surface with Slate100 border
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .clickable { viewModel.navigateToDetail("streak") },
            colors = CardDefaults.cardColors(containerColor = Slate50),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, Slate100)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Orange100),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔥", fontSize = 22.sp)
                    }

                    Column {
                        Text(
                            text = "${viewModel.userStreakCount} Day Streak",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                            color = TextDark
                        )
                        Text(
                            text = if (viewModel.streakCompletedToday) "Completed for today!" else "Don't miss today's update!",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate500
                        )
                    }
                }

                Button(
                    onClick = { viewModel.claimStreak() },
                    colors = ButtonDefaults.buttonColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, Slate200),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(
                        text = if (viewModel.streakCompletedToday) "LOGGED" else "LOG TODAY",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (viewModel.streakCompletedToday) Slate400 else TextDark,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Scorsese Quote of the Day: Preserved and styled beautifully in Slate theme
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            colors = CardDefaults.cardColors(containerColor = Slate50),
            border = BorderStroke(1.dp, Slate100),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "“Cinema is a matter of what's in the frame and what's out.”",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        lineHeight = 20.sp
                    ),
                    color = TextDark
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "— Martin Scorsese",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate400,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(AccentBlueSoft)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "💡 Quote of the Day",
                            fontSize = 10.sp,
                            color = Blue600,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Continue Conversation Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Continue Chatting",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
            TextButton(onClick = { viewModel.navigateToTab("chat") }) {
                Text("See all", color = Blue600, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Immersive AI companion spotlight card from HTML
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(24.dp), spotColor = Blue600.copy(alpha = 0.3f)),
            colors = CardDefaults.cardColors(containerColor = Blue600),
            shape = RoundedCornerShape(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(Blue500, Blue600),
                            radius = 600f,
                            center = Offset(400f, 400f)
                        )
                    )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    val comp = viewModel.companions[0] // Primary Cinephile companion
                    val lastMsg = viewModel.chatMessages[comp.id]?.lastOrNull()?.first ?: comp.initialMessage

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Blurred-ring round circle avatar from HTML
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .border(width = 2.dp, color = PureWhite.copy(alpha = 0.3f), shape = CircleShape)
                                .background(PureWhite.copy(alpha = 0.2f), shape = CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(comp.emoji, fontSize = 24.sp)
                        }

                        Column {
                            Text(
                                text = comp.name,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = PureWhite
                            )
                            Text(
                                text = "Active 5m ago",
                                fontSize = 11.sp,
                                color = PureWhite.copy(alpha = 0.7f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "\"$lastMsg\"",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            lineHeight = 20.sp
                        ),
                        color = PureWhite.copy(alpha = 0.9f),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = {
                                viewModel.selectedCompanion = comp
                                viewModel.navigateToTab("chat")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = PureWhite),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                        ) {
                            Text(
                                text = "Chat Now",
                                color = Blue600,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }

                        IconButton(
                            onClick = {
                                viewModel.startVoiceCall(comp)
                                viewModel.navigateToDetail("voice_call")
                            },
                            modifier = Modifier
                                .size(46.dp)
                                .background(Blue500, shape = RoundedCornerShape(16.dp))
                                .border(width = 1.dp, color = PureWhite.copy(alpha = 0.2f), shape = RoundedCornerShape(16.dp))
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Call,
                                contentDescription = "Voice Call",
                                tint = PureWhite,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Horizontal Row of Other Companions
        Text(
            text = "More Companions",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = Slate500,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Take the second and third companions for horizontal variety
            items(viewModel.companions.drop(1)) { comp ->
                Row(
                    modifier = Modifier
                        .width(200.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Slate50)
                        .border(width = 1.dp, color = Slate100, shape = RoundedCornerShape(16.dp))
                        .clickable {
                            viewModel.selectedCompanion = comp
                            viewModel.navigateToTab("chat")
                        }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Slate200),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(comp.emoji, fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = comp.name,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = comp.title,
                            fontSize = 11.sp,
                            color = Slate500,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Trending now section heading
        Text(
            text = "Trending Fandoms",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextDark,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // High-fidelity horizontal cards list matching custom poster aesthetics in HTML
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(viewModel.movies) { movie ->
                Box(
                    modifier = Modifier
                        .width(160.dp)
                        .height(210.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(movie.gradientStartHex), Color(movie.gradientEndHex))
                            )
                        )
                        .clickable {
                            viewModel.selectedMovie = movie
                            viewModel.navigateToDetail("movie_detail")
                        }
                ) {
                    // Dark ambient poster bottom-gradient overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                                    startY = 100f
                                )
                            )
                    )

                    // Large glowing emoji poster centered
                    Text(
                        text = movie.posterEmoji,
                        fontSize = 44.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    // Details at the absolute bottom
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = movie.title,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "⭐ ${movie.rating} • ${movie.countdownDays}d left",
                            color = PureWhite.copy(alpha = 0.8f),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// 5. AI CHAT SCREEN
// ==========================================
@Composable
fun ChatScreen(viewModel: FanRingsViewModel) {
    val companion = viewModel.selectedCompanion
    val messages = viewModel.chatMessages[companion.id].orEmpty()
    var textInput by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Chat top header with selected avatar and Call toggle action
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawLine(
                        color = AppleMediumGray,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 1.dp.toPx()
                    )
                }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Back button if we are looking at detail, otherwise show dropdown / profile icon
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
                    .clickable { viewModel.navigateToTab("home") },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = TextDark,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Companion details
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(companion.colorHex)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(companion.emoji, fontSize = 22.sp)
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = companion.name,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextDark
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(if (viewModel.isTyping) AppleTeal else Color(0xFF34C759))
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (viewModel.isTyping) "typing..." else "Online Companion",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextGray
                        )
                    }
                }
            }

            // Voice call launch button
            IconButton(
                onClick = {
                    viewModel.startVoiceCall(companion)
                    viewModel.navigateToDetail("voice_call")
                },
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(AccentBlueSoft)
            ) {
                Icon(
                    imageVector = Icons.Filled.Call,
                    contentDescription = "Voice Call",
                    tint = AppleBlue,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        // Messages scrolling view
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(messages) { msg ->
                    val isUser = msg.second
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                    ) {
                        if (!isUser) {
                            Box(
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color(companion.colorHex))
                                    .align(Alignment.Bottom),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(companion.emoji, fontSize = 16.sp)
                            }
                        }

                        // Message bubble
                        Box(
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 16.dp,
                                        topEnd = 16.dp,
                                        bottomStart = if (isUser) 16.dp else 4.dp,
                                        bottomEnd = if (isUser) 4.dp else 16.dp
                                    )
                                )
                                .background(if (isUser) AppleBlue else AppleLightGray)
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                                .widthIn(max = 260.dp)
                        ) {
                            Text(
                                text = msg.first,
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                                color = if (isUser) PureWhite else TextDark
                            )
                        }
                    }
                }

                // Smooth Typing Indicator
                if (viewModel.isTyping) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color(companion.colorHex)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(companion.emoji, fontSize = 16.sp)
                            }

                            // Pulsing dots box
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(AppleLightGray)
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = "•••",
                                    color = TextGray,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Clean message composer bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Audio mic icon button (looks like voice composer)
            IconButton(
                onClick = {
                    viewModel.startVoiceCall(companion)
                    viewModel.navigateToDetail("voice_call")
                },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
            ) {
                Icon(
                    imageVector = Icons.Filled.Mic,
                    contentDescription = "Voice Call",
                    tint = TextGray,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Input field
            OutlinedTextField(
                value = textInput,
                onValueChange = { textInput = it },
                placeholder = { Text("Ask anything about films...", color = TextLightGray, fontSize = 14.sp) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("chat_input"),
                maxLines = 3,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(
                    onSend = {
                        if (textInput.isNotBlank()) {
                            viewModel.sendMessage(companion.id, textInput)
                            textInput = ""
                            keyboardController?.hide()
                        }
                    }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppleMediumGray,
                    unfocusedBorderColor = AppleLightGray,
                    focusedContainerColor = AppleLightGray,
                    unfocusedContainerColor = AppleLightGray
                ),
                shape = RoundedCornerShape(22.dp)
            )

            // Circular send button
            IconButton(
                onClick = {
                    if (textInput.isNotBlank()) {
                        viewModel.sendMessage(companion.id, textInput)
                        textInput = ""
                        keyboardController?.hide()
                    }
                },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(if (textInput.isNotBlank()) AppleBlue else AppleLightGray),
                enabled = textInput.isNotBlank()
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send",
                    tint = if (textInput.isNotBlank()) PureWhite else TextLightGray,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

// ==========================================
// 6. VOICE CALL SCREEN
// ==========================================
@Composable
fun VoiceCallScreen(viewModel: FanRingsViewModel) {
    val companion = viewModel.selectedCompanion

    val min = viewModel.callDurationSeconds / 60
    val sec = viewModel.callDurationSeconds % 60
    val timerStr = String.format("%02d:%02d", min, sec)

    // Infinitely bouncing waveforms simulation using animateFloat
    val infiniteTransition = rememberInfiniteTransition(label = "waveform_anim")
    val waveHeight1 by infiniteTransition.animateFloat(
        initialValue = 10f,
        targetValue = 60f,
        animationSpec = infiniteRepeatable(tween(800, easing = LinearEasing), repeatMode = RepeatMode.Reverse),
        label = "w1"
    )
    val waveHeight2 by infiniteTransition.animateFloat(
        initialValue = 40f,
        targetValue = 15f,
        animationSpec = infiniteRepeatable(tween(600, easing = LinearEasing), repeatMode = RepeatMode.Reverse),
        label = "w2"
    )
    val waveHeight3 by infiniteTransition.animateFloat(
        initialValue = 15f,
        targetValue = 70f,
        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing), repeatMode = RepeatMode.Reverse),
        label = "w3"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Info
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 40.dp)
            ) {
                Text(
                    text = "FanRings Voice AI",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = AppleBlue
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = companion.voiceStyle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGray
                )
            }

            // Big Circular Avatar + Ripple Glowing Circle inside Canvas
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .clip(CircleShape)
                        .background(Color(companion.colorHex))
                        .shadow(2.dp, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(companion.emoji, fontSize = 72.sp)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = companion.name,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Timer
                Text(
                    text = timerStr,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = TextDark
                )
            }

            // Animated Waveform Canvas Graphic
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .padding(horizontal = 48.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val waveHeights = listOf(waveHeight1, waveHeight3, waveHeight2, waveHeight1, waveHeight3, waveHeight2, waveHeight1)
                waveHeights.forEach { height ->
                    Box(
                        modifier = Modifier
                            .width(6.dp)
                            .height(height.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(AppleBlue, AppleTeal)
                                )
                            )
                    )
                }
            }

            // Control Buttons: Mute, End Call, Speaker
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Mute
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(
                        onClick = { viewModel.isMuted = !viewModel.isMuted },
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(if (viewModel.isMuted) Color.LightGray else AppleLightGray)
                    ) {
                        Icon(
                            imageVector = if (viewModel.isMuted) Icons.Filled.MicOff else Icons.Filled.Mic,
                            contentDescription = "Mute",
                            tint = TextDark
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Mute", fontSize = 11.sp, color = TextGray, fontWeight = FontWeight.Medium)
                }

                // End Call (Crimson red)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(
                        onClick = {
                            viewModel.endVoiceCall()
                            viewModel.navigateBack()
                        },
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF3B30))
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CallEnd,
                            contentDescription = "End Call",
                            tint = PureWhite,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("End", fontSize = 12.sp, color = Color(0xFFFF3B30), fontWeight = FontWeight.Bold)
                }

                // Speaker toggle
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(
                        onClick = { viewModel.isSpeakerOn = !viewModel.isSpeakerOn },
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(if (viewModel.isSpeakerOn) AccentBlueSoft else AppleLightGray)
                    ) {
                        Icon(
                            imageVector = if (viewModel.isSpeakerOn) Icons.Filled.VolumeUp else Icons.Filled.VolumeMute,
                            contentDescription = "Speaker",
                            tint = if (viewModel.isSpeakerOn) AppleBlue else TextDark
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Speaker", fontSize = 11.sp, color = TextGray, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

// ==========================================
// 7. EXPLORE SCREEN
// ==========================================
@Composable
fun ExploreScreen(viewModel: FanRingsViewModel) {
    val filteredMovies = viewModel.movies.filter {
        val matchesSearch = it.title.lowercase().contains(viewModel.searchQuery.lowercase()) ||
                it.description.lowercase().contains(viewModel.searchQuery.lowercase())
        val matchesTab = viewModel.selectedExploreTab == "All" || it.category == viewModel.selectedExploreTab
        matchesSearch && matchesTab
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Search Input Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = viewModel.searchQuery,
                onValueChange = { viewModel.searchQuery = it },
                placeholder = { Text("Search upcoming, movies, videos...", color = TextLightGray, fontSize = 14.sp) },
                leadingIcon = {
                    Icon(imageVector = Icons.Filled.Search, contentDescription = "Search", tint = TextLightGray)
                },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("explore_search_input"),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppleMediumGray,
                    unfocusedBorderColor = AppleLightGray,
                    focusedContainerColor = AppleLightGray,
                    unfocusedContainerColor = AppleLightGray
                ),
                shape = RoundedCornerShape(12.dp)
            )
        }

        // Tabs Selector (All, Movies, Updates, Videos)
        val tabs = listOf("All", "Movies", "Updates", "Videos")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.forEach { tabName ->
                val active = viewModel.selectedExploreTab == tabName
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (active) AppleBlue else AppleLightGray)
                        .clickable { viewModel.selectedExploreTab = tabName }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = tabName,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (active) PureWhite else TextGray
                    )
                }
            }
        }

        // Scrolling Explore list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Big Upcoming Release Countdown Card (Only displayed in 'All' or 'Movies')
            if (viewModel.searchQuery.isEmpty() && (viewModel.selectedExploreTab == "All" || viewModel.selectedExploreTab == "Movies")) {
                item {
                    val featured = viewModel.movies.first() // Chronicles of Nebula
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                            .shadow(2.dp, RoundedCornerShape(20.dp))
                            .clickable {
                                viewModel.selectedMovie = featured
                                viewModel.navigateToDetail("movie_detail")
                            },
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, AppleLightGray)
                    ) {
                        Column {
                            // Cinematic visual banner with beautiful Apple gradient representation
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(Color(featured.gradientStartHex), Color(featured.gradientEndHex))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(featured.posterEmoji, fontSize = 54.sp)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(PureWhite.copy(alpha = 0.25f))
                                            .padding(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "LAUNCHING IN ${featured.countdownDays} DAYS 🚀",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 11.sp,
                                            color = PureWhite
                                        )
                                    }
                                }
                            }

                            Column(modifier = Modifier.padding(18.dp)) {
                                Text(
                                    text = featured.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextDark
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = featured.description,
                                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 16.sp),
                                    color = TextGray,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Release Date: ${featured.releaseDate}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextLightGray
                                    )
                                    Text(
                                        text = "Explore Details →",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = AppleBlue,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Regular List Cards
            item {
                Text(
                    text = "Discover Releases",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextDark,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }

            if (filteredMovies.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🎬", fontSize = 48.sp)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("No match found", color = TextGray, fontWeight = FontWeight.Bold)
                            Text("Try adjusting your keyword filter", color = TextLightGray, fontSize = 12.sp)
                        }
                    }
                }
            } else {
                items(filteredMovies) { movie ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                            .shadow(1.dp, RoundedCornerShape(14.dp))
                            .clickable {
                                viewModel.selectedMovie = movie
                                viewModel.navigateToDetail("movie_detail")
                            },
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, AppleLightGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(Color(movie.gradientStartHex), Color(movie.gradientEndHex))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(movie.posterEmoji, fontSize = 32.sp)
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = movie.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TextDark
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = movie.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextGray,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(AccentBlueSoft)
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(movie.category, fontSize = 9.sp, color = AppleBlue, fontWeight = FontWeight.Black)
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "★ ${movie.rating}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TextDark
                                    )
                                }
                            }

                            Icon(
                                imageVector = Icons.Filled.ChevronRight,
                                contentDescription = "Detail",
                                tint = TextLightGray
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 8. MOVIE DETAILS SCREEN
// ==========================================
@Composable
fun MovieDetailsScreen(viewModel: FanRingsViewModel) {
    val movie = viewModel.selectedMovie ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .verticalScroll(rememberScrollState())
    ) {
        // Top visual landscape hero area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(movie.gradientStartHex), Color(movie.gradientEndHex))
                    )
                )
        ) {
            // Close / back button overlay
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.Start
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(PureWhite.copy(alpha = 0.8f))
                        .clickable { viewModel.navigateBack() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextDark,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Floating movie emoji
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(PureWhite.copy(alpha = 0.2f))
                    .align(Alignment.Center),
                contentAlignment = Alignment.Center
            ) {
                Text(movie.posterEmoji, fontSize = 54.sp)
            }
        }

        // Details content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // Category tag and Star rating
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(AccentBlueSoft)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = movie.category.uppercase(),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        color = AppleBlue
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Filled.Star, contentDescription = "Rating", tint = AppleBlue, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = movie.rating, fontWeight = FontWeight.Bold, color = TextDark, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Movie Title
            Text(
                text = movie.title,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.5).sp
                ),
                color = TextDark
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Sub-details
            Text(
                text = "Release Date: ${movie.releaseDate}",
                style = MaterialTheme.typography.bodySmall,
                color = TextLightGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Description
            Text(
                text = "Synopsis",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = movie.description,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                color = TextGray
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Cast row
            Text(
                text = "Starring Cast",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(movie.cast) { star ->
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(AppleLightGray)
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(star.emoji, fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(text = star.name, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark)
                            Text(text = star.role, fontSize = 9.sp, color = TextGray)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Watch Trailer / Interact button
            Button(
                onClick = {
                    // Simulating trailer launch
                    viewModel.addNotification(
                        title = "Trailer Stream 📽️",
                        content = "Simulated streaming of '${movie.title}' trailer complete. Rate it now!",
                        type = "Updates"
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = AppleBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("watch_trailer_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Filled.PlayArrow, contentDescription = "Play")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Watch Official Trailer", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }
        }
    }
}

// ==========================================
// 9. COMMUNITY SCREEN
// ==========================================
@Composable
fun CommunityScreen(viewModel: FanRingsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Community Title Header & Create Post trigger
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Community Ring",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )

            IconButton(
                onClick = { viewModel.navigateToDetail("create_post") },
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Create Post", tint = AppleBlue)
            }
        }

        // Tabs: For You, Following, Trending
        val commTabs = listOf("For You", "Following", "Trending")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            commTabs.forEach { tabName ->
                val active = viewModel.selectedCommunityTab == tabName
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (active) AppleBlue else AppleLightGray)
                        .clickable { viewModel.selectedCommunityTab = tabName }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = tabName,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (active) PureWhite else TextGray
                    )
                }
            }
        }

        // Post feeds list
        Box(modifier = Modifier.weight(1f)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 72.dp, top = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.posts) { post ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .shadow(1.dp, RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, AppleLightGray)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // User Info Row
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(AppleLightGray),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(post.authorEmoji, fontSize = 20.sp)
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = post.authorName,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = TextDark
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        // Premium Member Badge
                                        if (post.authorRole.contains("Premium")) {
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(4.dp))
                                                    .background(Color(0xFFFFF3E0))
                                                    .padding(horizontal = 4.dp, vertical = 1.dp)
                                            ) {
                                                Text("👑 PRO", fontSize = 8.sp, color = Color(0xFFFF9500), fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                    Text(text = "${post.authorRole}  •  ${post.timeAgo}", fontSize = 10.sp, color = TextLightGray)
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Post content
                            Text(
                                text = post.content,
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                                color = TextDark
                            )

                            // Post Image Attachment (gradient layout representing premium visuals)
                            if (post.imageGradientStart != null && post.imageGradientEnd != null && post.imageEmoji != null) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(130.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            Brush.linearGradient(
                                                colors = listOf(Color(post.imageGradientStart), Color(post.imageGradientEnd))
                                            )
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(post.imageEmoji, fontSize = 48.sp)
                                }
                            }

                            // Interactive Poll Content
                            if (post.pollOptions.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    val totalVotes = post.pollVotes.sum().coerceAtLeast(1)
                                    val voted = post.userVotedIndex != null

                                    post.pollOptions.forEachIndexed { idx, option ->
                                        val voteCount = post.pollVotes.getOrElse(idx) { 0 }
                                        val percent = (voteCount * 100) / totalVotes

                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(40.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(AppleLightGray)
                                                .clickable(enabled = !voted) {
                                                    viewModel.voteInPoll(post.id, idx)
                                                }
                                        ) {
                                            // Progress backing fill
                                            if (voted) {
                                                Box(
                                                    modifier = Modifier
                                                        .fillMaxHeight()
                                                        .fillMaxWidth(percent / 100f)
                                                        .background(AppleBlue.copy(alpha = 0.15f))
                                                )
                                            }

                                            Row(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(horizontal = 12.dp),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    if (post.userVotedIndex == idx) {
                                                        Icon(
                                                            imageVector = Icons.Filled.Check,
                                                            contentDescription = "Voted",
                                                            tint = AppleBlue,
                                                            modifier = Modifier
                                                                .size(16.dp)
                                                                .padding(end = 4.dp)
                                                        )
                                                    }
                                                    Text(
                                                        text = option,
                                                        fontSize = 12.sp,
                                                        fontWeight = if (post.userVotedIndex == idx) FontWeight.Bold else FontWeight.Medium,
                                                        color = TextDark
                                                    )
                                                }
                                                if (voted) {
                                                    Text(
                                                        text = "$percent% ($voteCount votes)",
                                                        fontSize = 10.sp,
                                                        color = TextGray,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Divider
                            Divider(color = AppleLightGray, modifier = Modifier.padding(bottom = 10.dp))

                            // Interactive Row actions (Like, comment, share)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Like
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .clickable { viewModel.toggleLikePost(post.id) }
                                        .padding(4.dp)
                                ) {
                                    Icon(
                                        imageVector = if (post.isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                        contentDescription = "Like",
                                        tint = if (post.isLiked) Color.Red else TextGray,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${post.likesCount}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (post.isLiked) Color.Red else TextGray
                                    )
                                }

                                // Comment
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.ChatBubbleOutline,
                                        contentDescription = "Comment",
                                        tint = TextGray,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${post.commentsCount}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = TextGray
                                    )
                                }

                                // Share
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .clickable {
                                            viewModel.addNotification(
                                                title = "Post Shared 🛸",
                                                content = "You shared ${post.authorName}'s post with your fandom network.",
                                                type = "Updates"
                                            )
                                        }
                                        .padding(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Share,
                                        contentDescription = "Share",
                                        tint = TextGray,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${post.sharesCount}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = TextGray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Floating action button
            FloatingActionButton(
                onClick = { viewModel.navigateToDetail("create_post") },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 20.dp, bottom = 20.dp)
                    .testTag("create_post_fab"),
                containerColor = AppleBlue,
                contentColor = PureWhite,
                shape = CircleShape
            ) {
                Icon(imageVector = Icons.Filled.Create, contentDescription = "Create post")
            }
        }
    }
}

// ==========================================
// 10. CREATE POST SCREEN
// ==========================================
@Composable
fun CreatePostScreen(viewModel: FanRingsViewModel) {
    var textInput by remember { mutableStateOf("") }
    var option1 by remember { mutableStateOf("") }
    var option2 by remember { mutableStateOf("") }
    var isPublic by remember { mutableStateOf(true) }
    var isPollActive by remember { mutableStateOf(false) }
    var selectedEmoji by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Header Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = { viewModel.navigateBack() }) {
                Text("Cancel", color = TextGray, fontWeight = FontWeight.SemiBold)
            }

            Text(
                text = "New Post",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )

            Button(
                onClick = {
                    val listOpts = if (isPollActive) listOf(option1, option2) else emptyList()
                    viewModel.createNewPost(textInput, listOpts, selectedEmoji, isPublic)
                    viewModel.navigateBack()
                },
                enabled = textInput.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = AppleBlue),
                shape = RoundedCornerShape(18.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                modifier = Modifier.height(36.dp).testTag("post_submit_button")
            ) {
                Text("Post", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }

        Divider(color = AppleLightGray)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Author info preview
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(AccentBlueSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Text("👋", fontSize = 18.sp)
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(text = viewModel.userName, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextDark)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isPublic) Icons.Filled.Public else Icons.Filled.Lock,
                            contentDescription = "Privacy",
                            modifier = Modifier.size(10.dp),
                            tint = TextLightGray
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = if (isPublic) "Public Ring" else "Private Ring", fontSize = 9.sp, color = TextLightGray)
                    }
                }
            }

            // Body content input
            OutlinedTextField(
                value = textInput,
                onValueChange = { textInput = it },
                placeholder = { Text("What is on your mind? Share a movie theory or cosmic update...", color = TextLightGray, fontSize = 14.sp) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .testTag("create_post_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                )
            )

            // Optional Image Attachment Placeholder Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Add Cosmic Art Graphic", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextDark)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val emojis = listOf("👽", "🪐", "🍿", "🤖")
                    emojis.forEach { emo ->
                        val selected = selectedEmoji == emo
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (selected) AccentBlueSoft else AppleLightGray)
                                .clickable { selectedEmoji = if (selected) null else emo }
                                .padding(8.dp)
                        ) {
                            Text(emo, fontSize = 16.sp)
                        }
                    }
                }
            }

            Divider(color = AppleLightGray)

            // Toggle Poll fields
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Filled.Poll, contentDescription = "Poll", tint = AppleBlue)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add Opinion Poll Option", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextDark)
                }

                Switch(
                    checked = isPollActive,
                    onCheckedChange = { isPollActive = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = AppleBlue, checkedTrackColor = AccentBlueSoft)
                )
            }

            if (isPollActive) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = option1,
                        onValueChange = { option1 = it },
                        placeholder = { Text("Option 1", color = TextLightGray) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                    OutlinedTextField(
                        value = option2,
                        onValueChange = { option2 = it },
                        placeholder = { Text("Option 2", color = TextLightGray) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }

            Divider(color = AppleLightGray)

            // Toggle Public/Private toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Publish to Public Universe", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextDark)
                    Text("Allow all ringfans to view this post", fontSize = 10.sp, color = TextGray)
                }

                Switch(
                    checked = isPublic,
                    onCheckedChange = { isPublic = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = AppleBlue, checkedTrackColor = AccentBlueSoft)
                )
            }
        }
    }
}

// ==========================================
// 11. NOTIFICATIONS SCREEN
// ==========================================
@Composable
fun NotificationsScreen(viewModel: FanRingsViewModel) {
    val filters = listOf("All", "Mentions", "Likes", "Updates")
    val filteredNotifs = viewModel.notifications.filter {
        viewModel.selectedNotificationFilter == "All" || it.type == viewModel.selectedNotificationFilter
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(AppleLightGray)
                        .clickable { viewModel.navigateBack() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Activity Updates",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = TextDark
                )
            }

            TextButton(onClick = { viewModel.markAllNotificationsAsRead() }) {
                Text("Mark Read", color = AppleBlue, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        // Filter chips row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filters.forEach { filterName ->
                val active = viewModel.selectedNotificationFilter == filterName
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (active) AppleBlue else AppleLightGray)
                        .clickable { viewModel.selectedNotificationFilter = filterName }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = filterName,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (active) PureWhite else TextGray
                    )
                }
            }
        }

        // List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            if (filteredNotifs.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(64.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🔔", fontSize = 48.sp)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Quiet in this sector", color = TextGray, fontWeight = FontWeight.Bold)
                            Text("No alerts in filter matching", color = TextLightGray, fontSize = 12.sp)
                        }
                    }
                }
            } else {
                items(filteredNotifs) { notif ->
                    val bulletEmoji = when (notif.type) {
                        "Mentions" -> "💬"
                        "Likes" -> "❤️"
                        else -> "⚙️"
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawLine(
                                    color = AppleLightGray,
                                    start = Offset(0f, size.height),
                                    end = Offset(size.width, size.height),
                                    strokeWidth = 1.dp.toPx()
                                )
                            }
                            .clickable { }
                            .padding(18.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(AppleLightGray),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(bulletEmoji, fontSize = 16.sp)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = notif.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = TextDark
                                )
                                Text(
                                    text = notif.time,
                                    fontSize = 9.sp,
                                    color = TextLightGray
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = notif.content,
                                fontSize = 12.sp,
                                color = TextGray,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 12. FAN STREAK SCREEN
// ==========================================
@Composable
fun FanStreakScreen(viewModel: FanRingsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
    ) {
        // Back Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
                    .clickable { viewModel.navigateBack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Streak Manager",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
        }

        // Giant Streaks Ring Visualizer
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .drawBehind {
                        // Drawing thick aesthetic grey ring
                        drawCircle(color = AppleLightGray, style = Stroke(width = 16.dp.toPx()))
                        // Draw blue arc representing active check-in level
                        drawArc(
                            brush = Brush.sweepGradient(listOf(AppleBlue, AppleTeal, AppleBlue)),
                            startAngle = -90f,
                            sweepAngle = 260f,
                            useCenter = false,
                            style = Stroke(width = 16.dp.toPx())
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔥", fontSize = 54.sp)
                    Text(
                        text = "${viewModel.userStreakCount}",
                        fontSize = 40.sp,
                        fontWeight = FontWeight.Black,
                        color = TextDark
                    )
                    Text(
                        text = "Active Days",
                        fontSize = 11.sp,
                        color = TextGray,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Encouragement message
            Text(
                text = "Fandom Loyalty Unlocked!",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Check in daily to accumulate rings, level up your companion relationships, and earn rare community credentials.",
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                color = TextGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 32.dp)
            )
        }

        // Calendar week row
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .shadow(1.dp, RoundedCornerShape(14.dp)),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, AppleLightGray)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Weekly Check-In Logs",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = TextDark,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    viewModel.streakDays.forEach { streakDay ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = streakDay.dayOfWeek, fontSize = 10.sp, color = TextLightGray, fontWeight = FontWeight.Bold)

                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (streakDay.isCompleted) AppleBlue
                                        else if (streakDay.isToday) AccentBlueSoft
                                        else AppleLightGray
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (streakDay.isCompleted) {
                                    Icon(imageVector = Icons.Filled.Check, contentDescription = "Completed", tint = PureWhite, modifier = Modifier.size(16.dp))
                                } else {
                                    Text(
                                        text = "${streakDay.dayOfMonth}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (streakDay.isToday) AppleBlue else TextGray
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Claim checkin button
        if (!viewModel.streakCompletedToday) {
            Button(
                onClick = { viewModel.claimStreak() },
                colors = ButtonDefaults.buttonColors(containerColor = AppleBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(50.dp)
                    .testTag("claim_streak_screen_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Log Today's Ring Check-In", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AccentBlueSoft)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🌟 Today's streak is secured! Come back tomorrow.",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = AppleBlue
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

// ==========================================
// 13. BADGES SCREEN
// ==========================================
@Composable
fun BadgesScreen(viewModel: FanRingsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Back header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
                    .clickable { viewModel.navigateBack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Fandom Credentials",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
        }

        // Subheader count
        val unlockedCount = viewModel.badges.count { it.isUnlocked }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Unlock rare custom badges via companion interactions", fontSize = 12.sp, color = TextGray)
            Text(
                text = "$unlockedCount / ${viewModel.badges.size} Unlocked",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = AppleBlue
            )
        }

        // Grid of badges
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.badges) { badge ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(1.dp, RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = if (badge.isUnlocked) PureWhite else AppleLightGray),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, if (badge.isUnlocked) AppleMediumGray else Color.Transparent)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Badge Icon Emoji
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(if (badge.isUnlocked) AccentBlueSoft else AppleMediumGray),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (badge.isUnlocked) badge.emoji else "🔒",
                                fontSize = 24.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = badge.title,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (badge.isUnlocked) TextDark else TextLightGray,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = badge.description,
                            fontSize = 10.sp,
                            color = TextGray,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            lineHeight = 13.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (badge.isUnlocked) AppleBlue.copy(alpha = 0.1f) else AppleMediumGray)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (badge.isUnlocked) "Unlocked" else "Locked",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (badge.isUnlocked) AppleBlue else TextLightGray
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 14. PROFILE SCREEN
// ==========================================
@Composable
fun ProfileScreen(viewModel: FanRingsViewModel) {
    var activeSubTab by remember { mutableStateOf("My Posts") } // "My Posts", "Saved", "History"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 72.dp)
    ) {
        // Profile Top Cover Gradient and Settings Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .background(Brush.linearGradient(listOf(AppleBlue, AppleTeal)))
        ) {
            // Settings Icon
            IconButton(
                onClick = { viewModel.navigateToDetail("settings") },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(10.dp)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(PureWhite.copy(alpha = 0.3f))
            ) {
                Icon(imageVector = Icons.Filled.Settings, contentDescription = "Settings", tint = PureWhite)
            }
        }

        // Avatar Overlay & Stats Info block
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Large Avatar Emoji overlapping the cover line
            Box(
                modifier = Modifier
                    .offset(y = (-50).dp)
                    .size(100.dp)
                    .clip(CircleShape)
                    .border(4.dp, PureWhite, CircleShape)
                    .background(AppleLightGray),
                contentAlignment = Alignment.Center
            ) {
                Text("👋", fontSize = 48.sp)
            }

            // User Info
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.offset(y = (-40).dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = viewModel.userName,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = TextDark
                    )
                    if (viewModel.isPremiumUser) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFFF9500))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("PRO", fontSize = 9.sp, color = PureWhite, fontWeight = FontWeight.Black)
                        }
                    }
                }

                Text(
                    text = "@rakesh_ringfan",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextGray
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Mini membership click
                if (!viewModel.isPremiumUser) {
                    TextButton(
                        onClick = { viewModel.navigateToDetail("premium") },
                        modifier = Modifier.height(34.dp)
                    ) {
                        Text("⭐ Try FanRings Premium", color = AppleBlue, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }

            // Followers / Following Stats Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-24).dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppleLightGray)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "12", fontWeight = FontWeight.Black, fontSize = 16.sp, color = TextDark)
                    Text(text = "Posts", fontSize = 10.sp, color = TextGray)
                }
                Box(modifier = Modifier.width(1.dp).height(24.dp).background(AppleMediumGray))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "${viewModel.userFollowers}", fontWeight = FontWeight.Black, fontSize = 16.sp, color = TextDark)
                    Text(text = "Followers", fontSize = 10.sp, color = TextGray)
                }
                Box(modifier = Modifier.width(1.dp).height(24.dp).background(AppleMediumGray))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "${viewModel.userFollowing}", fontWeight = FontWeight.Black, fontSize = 16.sp, color = TextDark)
                    Text(text = "Following", fontSize = 10.sp, color = TextGray)
                }
            }
        }

        // Section details (Streaks and Credentials shortcuts)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Streak manager
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { viewModel.navigateToDetail("streak") },
                colors = CardDefaults.cardColors(containerColor = AppleLightGray),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("🔥 Daily Streak", fontSize = 10.sp, color = TextGray, fontWeight = FontWeight.Bold)
                    Text(text = "${viewModel.userStreakCount} Days", fontWeight = FontWeight.Black, fontSize = 16.sp, color = TextDark)
                }
            }

            // Badge manager
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { viewModel.navigateToDetail("badges") },
                colors = CardDefaults.cardColors(containerColor = AppleLightGray),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("🏆 Badges Earned", fontSize = 10.sp, color = TextGray, fontWeight = FontWeight.Bold)
                    Text(text = "${viewModel.badges.count { it.isUnlocked }} Unlocked", fontWeight = FontWeight.Black, fontSize = 16.sp, color = TextDark)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Profile content tabs selector
        val profileTabs = listOf("My Posts", "Saved Posts", "History")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            profileTabs.forEach { tabName ->
                val active = activeSubTab == tabName
                Column(
                    modifier = Modifier
                        .clickable { activeSubTab = tabName }
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = tabName,
                        fontSize = 13.sp,
                        fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                        color = if (active) AppleBlue else TextGray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .height(2.dp)
                            .width(48.dp)
                            .background(if (active) AppleBlue else Color.Transparent)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Content Area List based on sub-tab
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (activeSubTab) {
                "My Posts" -> {
                    // Render user's post
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, AppleLightGray),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("Rakesh  •  Just now", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = TextDark)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Highly recommend talking with Cinephile AI if you are trying to analyze movie storyboards. Mind blown!",
                                fontSize = 12.sp,
                                color = TextGray
                            )
                        }
                    }
                }
                "Saved Posts" -> {
                    Text(
                        text = "No saved post updates yet.",
                        fontSize = 12.sp,
                        color = TextLightGray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    )
                }
                else -> {
                    // History logs
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            "Completed check-in streak verification" to "Today",
                            "Started voice call with Cinephile AI" to "Yesterday",
                            "Joined the StarGuide Gossip Ring" to "3 days ago"
                        ).forEach { hist ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(AppleLightGray)
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(hist.first, fontSize = 11.sp, color = TextDark, fontWeight = FontWeight.Medium)
                                Text(hist.second, fontSize = 10.sp, color = TextLightGray)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 15. PREMIUM SCREEN
// ==========================================
@Composable
fun PremiumScreen(viewModel: FanRingsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Back Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
                    .clickable { viewModel.navigateBack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(18.dp))
            }
        }

        // Giant Crown Hero Emoji & Glow
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFF3E0)),
                contentAlignment = Alignment.Center
            ) {
                Text("👑", fontSize = 54.sp)
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "FanRings Premium",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.5).sp
                ),
                color = TextDark
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Unlock the ultimate VIP fan galaxy experience",
                style = MaterialTheme.typography.bodyMedium,
                color = TextGray,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Premium Benefits Rows
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            val benefits = listOf(
                "💬 Unlimited AI Chats" to "Message companions without daily quotas or delays.",
                "🎙️ Unlimited Voice Calls" to "Experience long-form voice calls with beautiful waveforms.",
                "✨ Exclusive Video Content" to "Early access to videos and director commentaries.",
                "🚀 Early Access Updates" to "Be the first to see casting updates and trailer release codes.",
                "🏅 Rare Premium Badges" to "Acquire VIP-only credentials and rank up instantly."
            )

            benefits.forEach { benefit ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AppleLightGray)
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(AccentBlueSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("★", color = AppleBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column {
                        Text(
                            text = benefit.first,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = TextDark
                        )
                        Text(
                            text = benefit.second,
                            fontSize = 11.sp,
                            color = TextGray
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Try Premium / Claim Membership Trigger
        if (!viewModel.isPremiumUser) {
            Button(
                onClick = {
                    viewModel.unlockBadge("badge_premium_crown")
                    viewModel.isPremiumUser = true
                    viewModel.addNotification(
                        title = "PRO Membership Active! 👑",
                        content = "Thank you for upgrading to FanRings Premium. Unlimited Companion access is unlocked!",
                        type = "Updates"
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = AppleBlue),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("claim_premium_button")
            ) {
                Text("Start Free Pro Trial", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFFFF3E0))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "👑 YOU ARE A PREMIUM USER",
                    fontWeight = FontWeight.Black,
                    fontSize = 13.sp,
                    color = Color(0xFFFF9500)
                )
            }
        }
    }
}

// ==========================================
// 16. SETTINGS SCREEN
// ==========================================
@Composable
fun SettingsScreen(viewModel: FanRingsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
    ) {
        // Back Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AppleLightGray)
                    .clickable { viewModel.navigateBack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Preferences",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = TextDark
            )
        }

        // Settings items
        val settingSections = listOf(
            "Account Settings" to "Configure email, nickname, and linked logins.",
            "Privacy & Security" to "Manage chat visibility and tracking cookies.",
            "Notifications" to "Mute casting news and companion responses.",
            "Appearance" to "System-enforced Light Theme configurations.",
            "Language" to "Select dialect (English, Spanish, French, etc.)",
            "Help & Support" to "View FAQs or write to fandom developers.",
            "About FanRings AI" to "Version 1.0.2 • Made with Love for true movie fans."
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            settingSections.forEach { section ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AppleLightGray)
                        .clickable {
                            // Quick interaction
                            viewModel.addNotification(
                                title = "Settings Update ⚙️",
                                content = "Modified '${section.first}' preferences successfully.",
                                type = "Updates"
                            )
                        }
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = section.first,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = TextDark
                        )
                        Text(
                            text = section.second,
                            fontSize = 11.sp,
                            color = TextGray
                        )
                    }

                    Icon(
                        imageVector = Icons.Filled.ChevronRight,
                        contentDescription = "Details",
                        tint = TextLightGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Premium Promo in Settings if not premium
            if (!viewModel.isPremiumUser) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.navigateToDetail("premium") }
                        .shadow(1.dp, RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Upgrade membership", fontWeight = FontWeight.Black, fontSize = 13.sp, color = Color(0xFFFF9500))
                            Text("Get unlimited chat & calls with stars", fontSize = 10.sp, color = TextGray)
                        }
                        Icon(imageVector = Icons.Filled.Star, contentDescription = "Star", tint = Color(0xFFFF9500))
                    }
                }
            }

            // Logout action button
            OutlinedButton(
                onClick = {
                    viewModel.currentRootFlow = "auth"
                    viewModel.navigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .height(48.dp)
                    .testTag("logout_button"),
                border = BorderStroke(1.dp, Color(0xFFFF3B30)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFF3B30)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Sign Out of FanRings", fontWeight = FontWeight.Bold)
            }
        }
    }
}
