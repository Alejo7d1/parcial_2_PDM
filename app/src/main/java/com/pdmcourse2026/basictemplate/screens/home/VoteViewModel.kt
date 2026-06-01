package com.pdmcourse2026.basictemplate.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdmcourse2026.basictemplate.data.api.KtorClient
import com.pdmcourse2026.basictemplate.data.model.Vote
import com.pdmcourse2026.basictemplate.data.repository.VoteApiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VoteViewModel : ViewModel() {
    private val repository = VoteApiRepository(KtorClient.client)

    private val _votes = MutableStateFlow<List<Vote>>(emptyList())
    val votes: StateFlow<List<Vote>> = _votes

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        fetchVotes()
    }

    fun fetchVotes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _votes.value = repository.getVotes()
            } catch (e: Exception) {
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun vote(id: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val result = repository.postVote(id)
            if (result.isSuccess) {
                onSuccess()
            }
        }
    }
}
