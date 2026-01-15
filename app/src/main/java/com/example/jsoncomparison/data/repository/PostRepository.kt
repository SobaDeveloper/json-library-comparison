package com.example.jsoncomparison.data.repository

import android.util.Log
import com.example.jsoncomparison.data.model.Post
import com.example.jsoncomparison.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.system.measureTimeMillis

@Singleton
class PostRepository @Inject constructor(
    private val apiService: ApiService
) {
    fun getPosts(): Flow<Result<List<Post>>> = flow {
        try {
            val duration = measureTimeMillis {
                val posts = apiService.getPosts()
                emit(Result.success(posts))
            }
            Log.d("Performance", "getPosts took $duration ms")
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun getPost(id: Int): Flow<Result<Post>> = flow {
        try {
            val post = apiService.getPost(id)
            emit(Result.success(post))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}