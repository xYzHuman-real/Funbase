package com.example.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate

class FanRingsViewModel : ViewModel() {

    // --- User Profile ---
    var userName by mutableStateOf("Rakesh")
    var userStreakCount by mutableStateOf(5)
    var isPremiumUser by mutableStateOf(false)
    var userFollowers by mutableStateOf(1420)
    var userFollowing by mutableStateOf(380)

    // --- Active Companion for Chat / Call ---
    val companions = listOf(
        Companion(
            id = "cinephile",
            name = "Cinephile AI",
            title = "Cinema Expert",
            emoji = "🎬",
            bio = "Your ultimate guide to cinema history, movie easter eggs, and directors' cuts. Specialized in film theory and sci-fi trivia.",
            initialMessage = "Hey there! I'm Cinephile AI. What movie are we talking about today? Have you checked out the upcoming release 'Chronicles of Nebula'?",
            voiceStyle = "Warm, resonant cinematic voice",
            colorHex = 0xFFE0F7FA
        ),
        Companion(
            id = "starguide",
            name = "StarGuide AI",
            title = "Pop Culture Companion",
            emoji = "✨",
            bio = "Expert on celebrity style, red carpet event trivia, and modern television. Here to gossip and discuss pop cultural phenomenons.",
            initialMessage = "OMG hi! StarGuide AI here ✨ Did you see the outfits from the galactic gala last night? Let's chat!",
            voiceStyle = "Energetic, expressive modern tone",
            colorHex = 0xFFFFF3E0
        ),
        Companion(
            id = "storytell",
            name = "StoryTell AI",
            title = "Fanfiction Weaver",
            emoji = "📚",
            bio = "An imaginative companion specializing in alternative movie endings, fanfictions, and world-building of your favorite characters.",
            initialMessage = "Welcome traveler! 📚 Let's write an alternate ending where the hero actually becomes the villain. What is your starting scenario?",
            voiceStyle = "Soft, storytelling narration tone",
            colorHex = 0xFFE8F5E9
        )
    )

    var selectedCompanion by mutableStateOf(companions[0])

    // --- Chat System ---
    var chatMessages by mutableStateOf(mapOf<String, List<Pair<String, Boolean>>>( // CompanionId -> List<Pair<MessageText, IsUser>>
        "cinephile" to listOf("Hey there! I'm Cinephile AI. What movie are we talking about today? Have you checked out the upcoming release 'Chronicles of Nebula'?" to false),
        "starguide" to listOf("OMG hi! StarGuide AI here ✨ Did you see the outfits from the galactic gala last night? Let's chat!" to false),
        "storytell" to listOf("Welcome traveler! 📚 Let's write an alternate ending where the hero actually becomes the villain. What is your starting scenario?" to false)
    ))

    var isTyping by mutableStateOf(false)

    // Send a message
    fun sendMessage(companionId: String, text: String) {
        val currentMessages = chatMessages[companionId].orEmpty().toMutableList()
        currentMessages.add(text to true)
        chatMessages = chatMessages + (companionId to currentMessages)

        // Simulated AI response delay
        isTyping = true
        viewModelScope.launch {
            delay(1500)
            val response = generateSimulatedReply(companionId, text)
            val updatedMessages = chatMessages[companionId].orEmpty().toMutableList()
            updatedMessages.add(response to false)
            chatMessages = chatMessages + (companionId to updatedMessages)
            isTyping = false

            // Automatically unlock chat badge on first reply
            unlockBadge("badge_first_chat")
        }
    }

    private fun generateSimulatedReply(companionId: String, userText: String): String {
        val lowerText = userText.lowercase()
        return when (companionId) {
            "cinephile" -> {
                if (lowerText.contains("nebula")) {
                    "Oh, 'Chronicles of Nebula' is going to be magnificent! The director used custom 70mm IMAX cameras for those orbital scenes. I hear the sound design was inspired by vintage space synthesizers!"
                } else if (lowerText.contains("movie") || lowerText.contains("film")) {
                    "Absolutely! Movie craftsmanship is unparalleled. Are you a fan of long-form tracking shots or do you prefer rapid, stylized editing?"
                } else {
                    "That's a fascinating perspective! As your fandom guide, I think we should compile a personalized watchlist based on that. What's your favorite film genre?"
                }
            }
            "starguide" -> {
                if (lowerText.contains("outfit") || lowerText.contains("dress") || lowerText.contains("style")) {
                    "Right?! The vintage archival piece they brought out was iconic. It's so rare to see hand-embroidered silver threads on a red carpet nowadays!"
                } else {
                    "No way! Tell me more! I absolutely live for these behind-the-scenes pop culture moments. Who is your absolute favorite icon right now?"
                }
            }
            "storytell" -> {
                "Intriguing setup! If we follow that path, a mysterious cosmic ring appears and begins humming in harmony with our protagonist's heartbeat. What happens next? Do they wear it, or throw it away?"
            }
            else -> "I hear you! Fandom is where the heart is. Let's explore more of this together!"
        }
    }

    // --- Voice Call System ---
    var isMuted by mutableStateOf(false)
    var isSpeakerOn by mutableStateOf(true)
    var callDurationSeconds by mutableStateOf(0)
    var isCallActive by mutableStateOf(false)
    private var callTimerJob: Job? = null

    fun startVoiceCall(companion: Companion) {
        selectedCompanion = companion
        isCallActive = true
        callDurationSeconds = 0
        callTimerJob = viewModelScope.launch {
            while (isCallActive) {
                delay(1000)
                callDurationSeconds++
                // Unlock voice badge after 10 seconds of call
                if (callDurationSeconds >= 10) {
                    unlockBadge("badge_voice_chatter")
                }
            }
        }
    }

    fun endVoiceCall() {
        isCallActive = false
        callTimerJob?.cancel()
        callTimerJob = null
    }

    // --- Explore (Movies & Updates) ---
    var searchQuery by mutableStateOf("")
    var selectedExploreTab by mutableStateOf("All") // "All", "Movies", "Updates", "Videos"

    val movies = listOf(
        Movie(
            id = "nebula",
            title = "Chronicles of Nebula",
            rating = "4.9",
            releaseDate = "July 1, 2026",
            countdownDays = 5,
            description = "An epic sci-fi odyssey across uncharted galaxies. When deep-space astronauts discover a mysterious celestial ring, they inadvertently trigger an ancient power capable of reshaping cosmic time and reality.",
            category = "Movies",
            posterEmoji = "🌌",
            cast = listOf(
                CastMember("Elena Vance", "Captain Sarah", "👩‍🚀"),
                CastMember("Marcus Cole", "Engineer Roy", "👨‍🔧"),
                CastMember("Kaelen Drass", "The Alien Oracle", "👽")
            ),
            trailerUrl = "https://example.com/trailer/nebula",
            gradientStartHex = 0xFF007AFF,
            gradientEndHex = 0xFF5AC8FA
        ),
        Movie(
            id = "midnight",
            title = "The Midnight Whispers",
            rating = "4.7",
            releaseDate = "July 12, 2026",
            countdownDays = 16,
            description = "A gritty, rain-slicked detective thriller set in a coastal town shrouded in secrets. A veteran investigator takes on a cold case only to uncover an underground guild with ties to the town's founding families.",
            category = "Movies",
            posterEmoji = "🕵️‍♂️",
            cast = listOf(
                CastMember("Jack Sterling", "Detective Cole", "🕵️‍♂️"),
                CastMember("Sienna Rose", "Clara the Witness", "👩"),
                CastMember("Arthur Pendelton", "The Mayor", "👨‍💼")
            ),
            trailerUrl = "https://example.com/trailer/midnight",
            gradientStartHex = 0xFF1C1C1E,
            gradientEndHex = 0xFF8E8E93
        ),
        Movie(
            id = "dust",
            title = "Kyoto Star Dust Love",
            rating = "4.8",
            releaseDate = "July 30, 2026",
            countdownDays = 34,
            description = "A sweeping, emotional romantic drama that tells the story of two childhood sweethearts who reconnect in Kyoto under a spectacular, once-in-a-century meteor shower.",
            category = "Updates",
            posterEmoji = "☄️",
            cast = listOf(
                CastMember("Haru Tanaka", "Self", "🧑"),
                CastMember("Aoi Sato", "Self", "👩")
            ),
            trailerUrl = "https://example.com/trailer/dust",
            gradientStartHex = 0xFFFF2D55,
            gradientEndHex = 0xFFFF9500
        ),
        Movie(
            id = "ringfan",
            title = "AI Companion Behind the Scenes",
            rating = "4.6",
            releaseDate = "Available Now",
            countdownDays = 0,
            description = "An exclusive look at how fan companions are created, training neural networks to capture cinematic nuances, and building safe interactive environments for movie enthusiasts.",
            category = "Videos",
            posterEmoji = "📹",
            cast = listOf(
                CastMember("Dr. Aris", "Lead AI Researcher", "👩‍🔬"),
                CastMember("Fandom Host", "Interviewer", "🎙️")
            ),
            trailerUrl = "https://example.com/trailer/behind",
            gradientStartHex = 0xFF30B0C7,
            gradientEndHex = 0xFF34C759
        )
    )

    var selectedMovie by mutableStateOf<Movie?>(null)

    // --- Community Stream & Posts ---
    var selectedCommunityTab by mutableStateOf("For You") // "For You", "Following", "Trending"

    var posts by mutableStateOf(listOf(
        Post(
            id = "post_1",
            authorName = "Aanya Sharma",
            authorRole = "Star Intern",
            authorEmoji = "👩‍🎨",
            content = "Is anyone else absolutely obsessing over the color grading in the 'Chronicles of Nebula' trailers? The oceanic color palette makes the alien worlds look so serene yet mysterious!",
            imageGradientStart = 0xFFE3F2FD,
            imageGradientEnd = 0xFF90CAF9,
            imageEmoji = "🌊👽",
            likesCount = 88,
            commentsCount = 12,
            sharesCount = 5,
            timeAgo = "10m ago"
        ),
        Post(
            id = "post_2",
            authorName = "Liam Stark",
            authorRole = "Cosmic Moderator",
            authorEmoji = "👨‍💻",
            content = "Poll: Which film are you streaming the second it launches next month?",
            imageGradientStart = null,
            imageGradientEnd = null,
            imageEmoji = null,
            pollOptions = listOf("Chronicles of Nebula", "The Midnight Whispers", "Kyoto Star Dust Love"),
            pollVotes = listOf(142, 64, 45),
            likesCount = 210,
            commentsCount = 47,
            sharesCount = 18,
            timeAgo = "1h ago"
        ),
        Post(
            id = "post_3",
            authorName = "Dev Patel",
            authorRole = "Movie Buff",
            authorEmoji = "🧔",
            content = "Cinephile AI just told me that Kyoto Star Dust Love has a hidden post-credits scene tribute. My heart is already melting. Fandom is wonderful! 😭❤️",
            imageGradientStart = 0xFFFCE4EC,
            imageGradientEnd = 0xFFF8BBD0,
            imageEmoji = "🌸☄️",
            likesCount = 42,
            commentsCount = 3,
            sharesCount = 1,
            timeAgo = "3h ago"
        )
    ))

    // Interactive functions for posts
    fun toggleLikePost(postId: String) {
        posts = posts.map { post ->
            if (post.id == postId) {
                val isNewLiked = !post.isLiked
                post.copy(
                    isLiked = isNewLiked,
                    likesCount = post.likesCount + if (isNewLiked) 1 else -1
                )
            } else post
        }
    }

    fun voteInPoll(postId: String, optionIndex: Int) {
        posts = posts.map { post ->
            if (post.id == postId && post.userVotedIndex == null) {
                val updatedVotes = post.pollVotes.toMutableList()
                updatedVotes[optionIndex] = updatedVotes[optionIndex] + 1
                post.copy(
                    pollVotes = updatedVotes,
                    userVotedIndex = optionIndex,
                    likesCount = post.likesCount + 1
                )
            } else post
        }
        unlockBadge("badge_voter")
    }

    fun createNewPost(content: String, pollOptions: List<String>, selectedEmoji: String?, privacyPublic: Boolean) {
        val newPost = Post(
            id = "post_${System.currentTimeMillis()}",
            authorName = userName,
            authorRole = if (isPremiumUser) "Premium RingFan" else "RingFan",
            authorEmoji = "👋",
            content = content,
            imageGradientStart = if (selectedEmoji != null) 0xFFE0F7FA else null,
            imageGradientEnd = if (selectedEmoji != null) 0xFF80DEEA else null,
            imageEmoji = selectedEmoji,
            pollOptions = pollOptions.filter { it.isNotBlank() },
            pollVotes = if (pollOptions.any { it.isNotBlank() }) List(pollOptions.filter { it.isNotBlank() }.size) { 0 } else emptyList(),
            likesCount = 0,
            commentsCount = 0,
            sharesCount = 0,
            timeAgo = "Just now"
        )
        posts = listOf(newPost) + posts
        unlockBadge("badge_first_post")
    }

    // --- Streak & Calendar ---
    var streakDays by mutableStateOf(listOf(
        StreakDay("Mon", 22, true),
        StreakDay("Tue", 23, true),
        StreakDay("Wed", 24, true),
        StreakDay("Thu", 25, true),
        StreakDay("Fri", 26, false, isToday = true), // 26th is today
        StreakDay("Sat", 27, false),
        StreakDay("Sun", 28, false)
    ))

    var streakCompletedToday by mutableStateOf(false)

    fun claimStreak() {
        if (!streakCompletedToday) {
            streakCompletedToday = true
            userStreakCount += 1
            streakDays = streakDays.map {
                if (it.isToday) it.copy(isCompleted = true) else it
            }
            unlockBadge("badge_streak_3")
        }
    }

    // --- Badges System ---
    var badges by mutableStateOf(listOf(
        Badge("badge_first_chat", "First Contact", "Have an interactive chat with an AI companion.", "💬", true, "Chat"),
        Badge("badge_streak_3", "Streak Guardian", "Maintain your daily fandom check-in streak.", "🔥", true, "Streaks"),
        Badge("badge_voter", "Vox Populi", "Vote in a community poll.", "🗳️", true, "Social"),
        Badge("badge_first_post", "Fan Voice", "Create your first community post.", "📣", false, "Social"),
        Badge("badge_voice_chatter", "Ethereal Echo", "Spend time in a voice call with an AI companion.", "🎙️", false, "Chat"),
        Badge("badge_premium_crown", "Supreme RingFan", "Activate FanRings Premium features.", "👑", false, "Premium")
    ))

    fun unlockBadge(badgeId: String) {
        badges = badges.map { badge ->
            if (badge.id == badgeId && !badge.isUnlocked) {
                // Add a notification about badge unlock
                addNotification(
                    title = "Badge Unlocked! 🏆",
                    content = "Congratulations! You have unlocked the '${badge.title}' badge.",
                    type = "Updates"
                )
                if (badgeId == "badge_premium_crown") {
                    isPremiumUser = true
                }
                badge.copy(isUnlocked = true)
            } else badge
        }
    }

    // --- Notifications System ---
    var selectedNotificationFilter by mutableStateOf("All") // "All", "Mentions", "Likes", "Updates"

    var notifications by mutableStateOf(listOf(
        NotificationItem(
            id = "notif_1",
            title = "Trending Update 🌟",
            content = "The rating for 'Chronicles of Nebula' surged to 4.9 based on 2,500 new premium member votes!",
            time = "10 mins ago",
            type = "Updates"
        ),
        NotificationItem(
            id = "notif_2",
            title = "Aanya Sharma liked your post",
            content = "They liked your comment on Cinephile's Kubrick discussion.",
            time = "1 hour ago",
            type = "Likes"
        ),
        NotificationItem(
            id = "notif_3",
            title = "Mentioned in #NebulaUniverse",
            content = "Liam Stark tagged you: '@Rakesh check out Cinephile's newest cinema breakdown!'",
            time = "5 hours ago",
            type = "Mentions"
        )
    ))

    fun addNotification(title: String, content: String, type: String) {
        val newNotif = NotificationItem(
            id = "notif_${System.currentTimeMillis()}",
            title = title,
            content = content,
            time = "Just now",
            type = type
        )
        notifications = listOf(newNotif) + notifications
    }

    fun markAllNotificationsAsRead() {
        notifications = notifications.map { it.copy(isRead = true) }
    }

    // --- Navigation Flow State ---
    // Root screens: "splash", "onboarding", "auth", "main" (with bottom navigation)
    var currentRootFlow by mutableStateOf("splash")
    var onboardingIndex by mutableStateOf(0)
    var isSignUpScreen by mutableStateOf(false)

    // Main screen active tab (bottom navigation): "home", "chat", "explore", "community", "profile"
    var currentMainTab by mutableStateOf("home")

    // Overlay/Detail navigation stacks:
    // - "voice_call" (active voice session)
    // - "movie_detail" (movie description)
    // - "create_post" (composer screen)
    // - "notifications" (notifs manager)
    // - "streak" (calendar/history stats)
    // - "badges" (badge catalog)
    // - "premium" (membership unlock)
    // - "settings" (preferences panel)
    var currentDetailOverlay by mutableStateOf<String?>(null)

    fun navigateToDetail(overlay: String) {
        currentDetailOverlay = overlay
    }

    fun navigateBack() {
        currentDetailOverlay = null
    }

    fun navigateToTab(tab: String) {
        currentMainTab = tab
        currentDetailOverlay = null // Dismiss full overlays when tab changes
    }
}
