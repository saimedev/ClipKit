package com.clipkit.core.network

sealed class ApiResponse<T>(
    val data: T? = null, val error: String? = null
) {
    class Idle<T>() : ApiResponse<T>()
    class Loading<T>() : ApiResponse<T>()
    class Failure<T>(error: String?) : ApiResponse<T>(error = error, data = null)
    class Success<T>(data: T) : ApiResponse<T>(data, error = null)
}

sealed class HttpRequestType {
    data object Get : HttpRequestType()
    data class Post(val body: Any?) : HttpRequestType()
}
