package com.example.googlebooksapi

import retrofit2.http.GET
import retrofit2.Call

private const val RELATIVE_URL = ""

interface BookApiInterface {
    @GET(RELATIVE_URL)
    fun getBookRequest() : Call<String>

}