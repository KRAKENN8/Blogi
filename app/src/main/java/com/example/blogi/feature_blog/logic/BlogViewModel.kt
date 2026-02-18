package com.example.blogi.feature_blog.logic

import androidx.lifecycle.ViewModel
import com.example.blogi.data.model.BlogPost

class BlogViewModel: ViewModel() {
    val posts = mutableListOf<BlogPost>()

    fun addpost(title: String, content: String) {
        val cleanTitle = title.trim()
        val cleanContent = content.trim()
        if (cleanTitle.isEmpty() || cleanContent.isEmpty())
            return

        posts.add(
            0,
            BlogPost(
                id = System.currentTimeMillis(),
                title = cleanTitle,
                content = cleanContent,
                createdAt = System.currentTimeMillis()
            )
        )
    }
}