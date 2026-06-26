package com.example.data

import java.time.LocalDate

data class Companion(
    val id: String,
    val name: String,
    val title: String,
    val emoji: String,
    val bio: String,
    val initialMessage: String,
    val voiceStyle: String,
    val colorHex: Long
)

data class CastMember(
    val name: String,
    val role: String,
    val emoji: String
)

data class Movie(
    val id: String,
    val title: String,
    val rating: String,
    val releaseDate: String,
    val countdownDays: Int,
    val description: String,
    val category: String, // Movies, Updates, Videos
    val posterEmoji: String,
    val cast: List<CastMember>,
    val trailerUrl: String,
    val gradientStartHex: Long,
    val gradientEndHex: Long
)

data class Post(
    val id: String,
    val authorName: String,
    val authorRole: String,
    val authorEmoji: String,
    val content: String,
    val imageGradientStart: Long?,
    val imageGradientEnd: Long?,
    val imageEmoji: String?,
    val pollOptions: List<String> = emptyList(),
    val pollVotes: List<Int> = emptyList(),
    val userVotedIndex: Int? = null,
    val likesCount: Int,
    val commentsCount: Int,
    val sharesCount: Int,
    val timeAgo: String,
    val isLiked: Boolean = false,
    val isShared: Boolean = false
)

data class Badge(
    val id: String,
    val title: String,
    val description: String,
    val emoji: String,
    val isUnlocked: Boolean,
    val category: String // "Social", "Streaks", "Premium", "Chat"
)

data class NotificationItem(
    val id: String,
    val title: String,
    val content: String,
    val time: String,
    val type: String, // "Mentions", "Likes", "Updates"
    val isRead: Boolean = false
)

data class StreakDay(
    val dayOfWeek: String, // "Mon", "Tue", etc.
    val dayOfMonth: Int,
    val isCompleted: Boolean,
    val isToday: Boolean = false
)
