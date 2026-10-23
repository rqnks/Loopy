package com.loopy.app.navigation

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.loopy.app.data.Product
import com.loopy.app.data.SampleData
import com.loopy.app.data.db.AuthRepository
import com.loopy.app.data.db.LoopyDatabase
import com.loopy.app.ui.components.EmptyState
import com.loopy.app.ui.components.LoopyTopBar
import com.loopy.app.ui.components.loopyClickable
import com.loopy.app.ui.screens.AddressScreen
import com.loopy.app.ui.screens.AuthScreen
import com.loopy.app.ui.screens.ChatScreen
import com.loopy.app.ui.screens.CheckoutScreen
import com.loopy.app.ui.screens.CreateOfferScreen
import com.loopy.app.ui.screens.FavoritesScreen
import com.loopy.app.ui.screens.HomeScreen
import com.loopy.app.ui.screens.MessagesScreen
import com.loopy.app.ui.screens.OfferDetailScreen
import com.loopy.app.ui.screens.OffersScreen
import com.loopy.app.ui.screens.OnboardingScreen
import com.loopy.app.ui.screens.OrderSuccessScreen
import com.loopy.app.ui.screens.PaymentScreen
import com.loopy.app.ui.screens.ProductDetailScreen
import com.loopy.app.ui.screens.ProfileScreen
import com.loopy.app.ui.screens.SearchScreen
import com.loopy.app.ui.state.AuthMode
import com.loopy.app.ui.state.LoopyState

object Routes {
    const val ONBOARDING = "onboarding"
    const val AUTH = "auth"
    const val HOME = "home"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val MESSAGES = "messages"
    const val PROFILE = "profile"
    const val PRODUCT = "product/{productId}"
    const val CHAT = "chat/{conversationId}"
    const val OFFERS = "offers"
    const val OFFER_DETAIL = "offer/{offerId}"
    const val CREATE_OFFER = "offer/create/{productId}"
    const val CHECKOUT = "checkout"
    const val ADDRESS = "address"
    const val PAYMENT = "payment"
    const val SUCCESS = "success"

    fun product(productId: String): String = "product/$productId"
    fun chat(conversationId: String): String = "chat/$conversationId"
    fun offer(offerId: String): String = "offer/$offerId"
    fun createOffer(productId: String): String = "offer/create/$productId"
}

private data class BottomDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

private val bottomDestinations = listOf(
    BottomDestination(
        route = Routes.HOME,
        label = "Naslovna",
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Outlined.Home
    ),
    BottomDestination(
        route = Routes.SEARCH,
        label = "Pretraži",
        icon = Icons.Outlined.Search,
        selectedIcon = Icons.Outlined.Search
    ),
    BottomDestination(
        route = Routes.FAVORITES,
        label = "Sačuvano",
        icon = Icons.Outlined.FavoriteBorder,
        selectedIcon = Icons.Filled.Favorite
    ),
    BottomDestination(
        route = Routes.MESSAGES,
        label = "Poruke",
        icon = Icons.Outlined.ChatBubbleOutline,
        selectedIcon = Icons.Filled.ChatBubble
    ),
    BottomDestination(
        route = Routes.PROFILE,
        label = "Profil",
        icon = Icons.Outlined.PersonOutline,
        selectedIcon = Icons.Filled.Person
    )
)

@Composable
fun LoopyApp() {
    val navController = rememberNavController()
    val state = remember { LoopyState() }
    val context = LocalContext.current
    val activity = context as? Activity
    val authRepository = remember {
        val db = LoopyDatabase.get(context)
        AuthRepository(db.userDao(), db.authEventDao())
    }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = bottomDestinations.any { it.route == currentRoute }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(Routes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    BackHandler(enabled = currentRoute == Routes.HOME) {
        activity?.finish()
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                LoopyBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route -> navigateToTab(route) }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.ONBOARDING,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                fadeIn(animationSpec = tween(220)) +
                    slideInHorizontally(
                        animationSpec = tween(260),
                        initialOffsetX = { it / 14 }
                    )
            },
            exitTransition = {
                fadeOut(animationSpec = tween(160))
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(220)) +
                    slideInHorizontally(
                        animationSpec = tween(260),
                        initialOffsetX = { -it / 14 }
                    )
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(160))
            }
        ) {
            composable(Routes.ONBOARDING) {
                OnboardingScreen(
                    onGetStarted = {
                        state.authMode = AuthMode.REGISTER
                        navController.navigate(Routes.AUTH)
                    },
                    onLogin = {
                        state.authMode = AuthMode.LOGIN
                        navController.navigate(Routes.AUTH)
                    }
                )
            }

            composable(Routes.AUTH) {
                AuthScreen(
                    initialMode = state.authMode,
                    repository = authRepository,
                    onBack = { navController.popBackStack() },
                    onAuthenticated = { fullName, email ->
                        state.currentUser = state.currentUser.copy(
                            fullName = fullName.ifBlank { state.currentUser.fullName },
                            email = email.ifBlank { state.currentUser.email }
                        )
                        state.isLoggedIn = true
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.AUTH) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Routes.HOME) {
                HomeScreen(
                    state = state,
                    onOpenSearch = { navigateToTab(Routes.SEARCH) },
                    onOpenMessages = { navigateToTab(Routes.MESSAGES) },
                    onOpenProfile = { navigateToTab(Routes.PROFILE) },
                    onOpenProduct = { productId ->
                        navController.navigate(Routes.product(productId))
                    }
                )
            }

            composable(Routes.SEARCH) {
                SearchScreen(
                    state = state,
                    onOpenProduct = { productId ->
                        navController.navigate(Routes.product(productId))
                    }
                )
            }

            composable(Routes.FAVORITES) {
                FavoritesScreen(
                    state = state,
                    onOpenProduct = { productId ->
                        navController.navigate(Routes.product(productId))
                    },
                    onOpenSearch = { navigateToTab(Routes.SEARCH) }
                )
            }

            composable(Routes.MESSAGES) {
                MessagesScreen(
                    state = state,
                    onOpenChat = { conversationId ->
                        state.markRead(conversationId)
                        navController.navigate(Routes.chat(conversationId))
                    }
                )
            }

            composable(Routes.PROFILE) {
                ProfileScreen(
                    state = state,
                    onOpenOffers = { navController.navigate(Routes.OFFERS) },
                    onOpenFavorites = { navigateToTab(Routes.FAVORITES) },
                    onOpenMessages = { navigateToTab(Routes.MESSAGES) },
                    onOpenAddress = { navController.navigate(Routes.ADDRESS) },
                    onLogout = {
                        state.isLoggedIn = false
                        navController.navigate(Routes.ONBOARDING) {
                            popUpTo(Routes.ONBOARDING) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = Routes.PRODUCT,
                arguments = listOf(navArgument("productId") { type = NavType.StringType })
            ) { entry ->
                val productId = entry.arguments?.getString("productId").orEmpty()
                val product = SampleData.productById(productId)
                if (product == null) {
                    MissingContentScreen(
                        title = "Artikal",
                        message = "Ovaj oglas više nije dostupan.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    ProductDetailScreen(
                        product = product,
                        state = state,
                        onBack = { navController.popBackStack() },
                        onBuy = {
                            state.selectedProduct = product
                            navController.navigate(Routes.CHECKOUT)
                        },
                        onMakeOffer = {
                            state.selectedProduct = product
                            navController.navigate(Routes.createOffer(product.id))
                        },
                        onOpenProduct = { similarId ->
                            navController.navigate(Routes.product(similarId))
                        }
                    )
                }
            }

            composable(
                route = Routes.CHAT,
                arguments = listOf(navArgument("conversationId") { type = NavType.StringType })
            ) { entry ->
                val conversationId = entry.arguments?.getString("conversationId").orEmpty()
                ChatScreen(
                    state = state,
                    conversationId = conversationId,
                    onBack = { navController.popBackStack() },
                    onOpenProduct = { productId ->
                        navController.navigate(Routes.product(productId))
                    },
                    onCreateOffer = { productId ->
                        navController.navigate(Routes.createOffer(productId))
                    }
                )
            }

            composable(Routes.OFFERS) {
                OffersScreen(
                    state = state,
                    onBack = { navController.popBackStack() },
                    onOpenOffer = { offerId ->
                        navController.navigate(Routes.offer(offerId))
                    }
                )
            }

            composable(
                route = Routes.OFFER_DETAIL,
                arguments = listOf(navArgument("offerId") { type = NavType.StringType })
            ) { entry ->
                val offerId = entry.arguments?.getString("offerId").orEmpty()
                OfferDetailScreen(
                    offerId = offerId,
                    state = state,
                    onBack = { navController.popBackStack() },
                    onOpenChat = { conversationId ->
                        navController.navigate(Routes.chat(conversationId))
                    },
                    onOpenProduct = { productId ->
                        navController.navigate(Routes.product(productId))
                    },
                    onCreateOffer = { productId ->
                        navController.navigate(Routes.createOffer(productId))
                    },
                    onCheckout = { product: Product ->
                        state.selectedProduct = product
                        navController.navigate(Routes.CHECKOUT)
                    }
                )
            }

            composable(
                route = Routes.CREATE_OFFER,
                arguments = listOf(navArgument("productId") { type = NavType.StringType })
            ) { entry ->
                val productId = entry.arguments?.getString("productId").orEmpty()
                val product = SampleData.productById(productId)
                if (product == null) {
                    MissingContentScreen(
                        title = "Nova ponuda",
                        message = "Artikal za koji želiš poslati ponudu više nije dostupan.",
                        onBack = { navController.popBackStack() }
                    )
                } else {
                    CreateOfferScreen(
                        product = product,
                        state = state,
                        onBack = { navController.popBackStack() },
                        onSent = { offerId ->
                            navController.navigate(Routes.offer(offerId)) {
                                popUpTo(Routes.CREATE_OFFER) { inclusive = true }
                            }
                        }
                    )
                }
            }

            composable(Routes.CHECKOUT) {
                CheckoutScreen(
                    state = state,
                    onBack = { navController.popBackStack() },
                    onEditAddress = { navController.navigate(Routes.ADDRESS) },
                    onContinue = { navController.navigate(Routes.PAYMENT) }
                )
            }

            composable(Routes.ADDRESS) {
                AddressScreen(
                    initialAddress = state.deliveryAddress,
                    onBack = { navController.popBackStack() },
                    onSaved = { address ->
                        state.deliveryAddress = address
                        navController.popBackStack()
                    }
                )
            }

            composable(Routes.PAYMENT) {
                PaymentScreen(
                    state = state,
                    onBack = { navController.popBackStack() },
                    onPaid = {
                        navController.navigate(Routes.SUCCESS) {
                            popUpTo(Routes.CHECKOUT) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.SUCCESS) {
                OrderSuccessScreen(
                    state = state,
                    onContinueShopping = { navigateToTab(Routes.HOME) },
                    onOpenMessages = { navigateToTab(Routes.MESSAGES) }
                )
            }
        }
    }
}

@Composable
private fun LoopyBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 8.dp),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 10.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomDestinations.forEach { destination ->
                BottomBarItem(
                    destination = destination,
                    selected = currentRoute == destination.route,
                    onClick = { onNavigate(destination.route) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun BottomBarItem(
    destination: BottomDestination,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            Color.Transparent
        },
        label = "bottomBarContainer"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        label = "bottomBarContent"
    )

    Column(
        modifier = modifier
            .padding(horizontal = 1.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(containerColor)
            .loopyClickable(scaleDown = 0.93f, onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = if (selected) destination.selectedIcon else destination.icon,
            contentDescription = destination.label,
            tint = contentColor,
            modifier = Modifier.size(21.dp)
        )
        Spacer(Modifier.size(3.dp))
        Text(
            text = destination.label,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1
        )
    }
}

@Composable
private fun MissingContentScreen(
    title: String,
    message: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LoopyTopBar(
            title = title,
            onBack = onBack
        )
        EmptyState(
            icon = Icons.Outlined.SearchOff,
            title = "Sadržaj nije pronađen",
            message = message,
            actionText = "Nazad",
            onAction = onBack
        )
    }
}
