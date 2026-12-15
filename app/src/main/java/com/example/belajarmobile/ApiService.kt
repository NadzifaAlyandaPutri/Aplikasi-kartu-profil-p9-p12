package com.example.belajarmobile

import retrofit2.http.GET

// Pertemuan 10-11: mengambil daftar pengguna menggunakan Retrofit + coroutine.
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}
