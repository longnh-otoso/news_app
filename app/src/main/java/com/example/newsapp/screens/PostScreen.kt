package com.example.newsapp.screens

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsapp.viewmodel.PostViewModel

@Composable
fun PostScreen (viewModel : PostViewModel = viewModel()) {
    val posts = viewModel.posts
    PostList(posts = posts)


}