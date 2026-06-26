package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.FanRingsViewModel
import com.example.ui.screens.*
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
    private val viewModel: FanRingsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppRouter(viewModel)
            }
        }
    }
}

@Composable
fun MainAppRouter(viewModel: FanRingsViewModel) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PureWhite
    ) {
        // Top-level root flows
        AnimatedContent(
            targetState = viewModel.currentRootFlow,
            transitionSpec = {
                fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
            },
            label = "root_flow_transition"
        ) { flow ->
            when (flow) {
                "splash" -> SplashScreen(viewModel)
                "onboarding" -> OnboardingScreen(viewModel)
                "auth" -> AuthScreen(viewModel)
                "main" -> MainScaffoldFlow(viewModel)
                else -> SplashScreen(viewModel)
            }
        }
    }
}

@Composable
fun MainScaffoldFlow(viewModel: FanRingsViewModel) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = PureWhite,
        bottomBar = {
            // Render bottom navigation bar ONLY if no detail overlay is actively open
            if (viewModel.currentDetailOverlay == null) {
                AppleBottomNavigationBar(
                    selectedTab = viewModel.currentMainTab,
                    onTabSelected = { tab -> viewModel.navigateToTab(tab) }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = paddingValues.calculateBottomPadding())
        ) {
            // Main content screens switcher
            when (viewModel.currentMainTab) {
                "home" -> HomeScreen(viewModel)
                "chat" -> ChatScreen(viewModel)
                "explore" -> ExploreScreen(viewModel)
                "community" -> CommunityScreen(viewModel)
                "profile" -> ProfileScreen(viewModel)
                else -> HomeScreen(viewModel)
            }

            // High-fidelity Slide-in / Scale-up Detail Overlays (Slide Up transitions)
            AnimatedVisibility(
                visible = viewModel.currentDetailOverlay != null,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                modifier = Modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(PureWhite)
                ) {
                    when (viewModel.currentDetailOverlay) {
                        "voice_call" -> VoiceCallScreen(viewModel)
                        "movie_detail" -> MovieDetailsScreen(viewModel)
                        "create_post" -> CreatePostScreen(viewModel)
                        "notifications" -> NotificationsScreen(viewModel)
                        "streak" -> FanStreakScreen(viewModel)
                        "badges" -> BadgesScreen(viewModel)
                        "premium" -> PremiumScreen(viewModel)
                        "settings" -> SettingsScreen(viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun AppleBottomNavigationBar(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    val items = listOf(
        NavigationTabItem("home", "Home", Icons.Filled.Home, Icons.Outlined.Home),
        NavigationTabItem("explore", "Explore", Icons.Filled.Search, Icons.Outlined.Search),
        NavigationTabItem("chat", "Companion", Icons.Filled.Chat, Icons.Outlined.Chat),
        NavigationTabItem("community", "Universe", Icons.Filled.Groups, Icons.Outlined.Groups),
        NavigationTabItem("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person)
    )

    // Sleek Custom Bottom Navigation Bar matching the HTML/Tailwind spec
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(PureWhite)
            .border(width = 1.dp, color = Slate100, shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val active = selectedTab == item.id

                if (item.id == "chat") {
                    // Floating central FAB matching Design HTML relative -top-4
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("nav_tab_${item.id}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .offset(y = (-16).dp)
                                .size(56.dp)
                                .shadow(elevation = 8.dp, shape = CircleShape, clip = false, spotColor = Blue600)
                                .border(width = 4.dp, color = PureWhite, shape = CircleShape)
                                .background(Blue600, shape = CircleShape)
                                .clickable { onTabSelected(item.id) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.activeIcon,
                                contentDescription = item.label,
                                tint = PureWhite,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onTabSelected(item.id) }
                            .padding(vertical = 8.dp)
                            .testTag("nav_tab_${item.id}"),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (active) item.activeIcon else item.inactiveIcon,
                            contentDescription = item.label,
                            tint = if (active) Blue600 else Slate400,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.label,
                            fontSize = 10.sp,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                            color = if (active) Blue600 else Slate500,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}

data class NavigationTabItem(
    val id: String,
    val label: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector
)

// Legacy greeting helper for unit/screenshot test compatibility
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}
