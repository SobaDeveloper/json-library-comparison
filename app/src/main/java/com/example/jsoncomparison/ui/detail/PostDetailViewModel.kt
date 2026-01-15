package com.example.jsoncomparison.ui.detail

import androidx.lifecycle.SavedStateHandle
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
class PostDetailViewModel @Inject constructor(
    private val repository: PostRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val postId: Int = checkNotNull(savedStateHandle["postId"])

    private val _viewState = MutableStateFlow<PostDetailViewState>(PostDetailViewState.Loading)
    val viewState: StateFlow<PostDetailViewState> = _viewState.asStateFlow()

    init {
        loadPost()
    }

    fun loadPost() {
        viewModelScope.launch {
            _viewState.value = PostDetailViewState.Loading
            repository.getPost(postId).collect { result ->
                _viewState.value = result.fold(
                    onSuccess = { PostDetailViewState.Success(it) },
                    onFailure = { PostDetailViewState.Error(it.message ?: "Unknown error") }
                )
            }
        }
    }
}

sealed interface PostDetailViewState {
    object Loading : PostDetailViewState
    data class Success(val post: Post) : PostDetailViewState
    data class Error(val message: String) : PostDetailViewState
}