package com.learning.composepokedexapp.utils

// This is a helper class that is used for handling API responses and manage states when making API calls
sealed class Result<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data : T) : Result<T>(data)
    class Error<T>(data : T? = null, message : String) : Result<T>(data, message)
    class Loading<T>(data : T? = null) : Result<T>(data)
}