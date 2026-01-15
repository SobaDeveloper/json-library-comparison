package com.example.jsoncomparison.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jsoncomparison.data.model.Post
import com.example.jsoncomparison.data.repository.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostListViewModel @Inject constructor(
    private val repository: PostRepository
) : ViewModel() {

    private val _viewState = MutableStateFlow<PostListViewState>(PostListViewState.Loading)
    val viewState: StateFlow<PostListViewState> = _viewState.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts() {
        viewModelScope.launch {
            _viewState.value = PostListViewState.Loading
            repository.getPosts().collect { result ->
                _viewState.value = result.fold(
                    onSuccess = { PostListViewState.Success(it) },
                    onFailure = { PostListViewState.Error(it.message ?: "Unknown error") }
                )
            }
        }
    }
}

sealed interface PostListViewState {
    object Loading : PostListViewState
    data class Success(val posts: List<Post>) : PostListViewState
    data class Error(val message: String) : PostListViewState
}