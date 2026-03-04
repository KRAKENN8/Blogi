package com.example.blogi.core.navigation

object AppDestinations {
    const val HOME = "home"
    const val CREATE = "create"
    const val PROFILE = "profile"

    const val POST_DETAIL = "post/{postId}"

    fun postDetailRoute(postId: Long): String = "post_detail/$postId"
}