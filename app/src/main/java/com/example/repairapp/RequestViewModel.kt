package com.example.repairapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RequestViewModel : ViewModel() {

    private val _requests = MutableStateFlow<List<ServiceRequest>>(emptyList())
    val requests: StateFlow<List<ServiceRequest>> = _requests

    private var nextId: Int = 1

    fun addRequest(
        ownerName: String,
        phone: String,
        model: String,
        description: String
    ) {
        val id = nextId++

        val newRequest = ServiceRequest(
            id = id,
            ownerName = ownerName,
            phone = phone,
            model = model,
            description = description,
            createdAt = System.currentTimeMillis(),
            status = RequestStatus.IN_PROGRESS
        )
        _requests.value = _requests.value + newRequest

        viewModelScope.launch {
            delay(2 * 60 * 1000L)

            _requests.value = _requests.value.map { old ->
                if (old.id == id && old.status == RequestStatus.IN_PROGRESS) {
                    old.copy(status = RequestStatus.DONE)
                } else {
                    old
                }
            }
        }
    }


    fun getRequest(id: Int): ServiceRequest? {
        return _requests.value.firstOrNull { it.id == id }
    }


    fun updateRequest(
        id: Int,
        ownerName: String,
        phone: String,
        model: String,
        description: String
    ) {
        _requests.value = _requests.value.map { old ->
            if (old.id == id) {
                old.copy(
                    ownerName = ownerName,
                    phone = phone,
                    model = model,
                    description = description
                )
            } else {
                old
            }
        }
    }
}
