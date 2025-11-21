package com.example.repairapp


enum class RequestStatus(val displayName: String) {
    IN_PROGRESS("В работе"),
    DONE("Выполнено")
}


data class ServiceRequest(
    val id: Int,
    val ownerName: String,
    val phone: String,
    val model: String,
    val description: String,
    val createdAt: Long,
    val status: RequestStatus
)

