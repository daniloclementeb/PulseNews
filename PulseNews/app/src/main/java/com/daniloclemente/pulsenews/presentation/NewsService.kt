package com.daniloclemente.pulsenews.presentation

import com.daniloclemente.pulsenews.presentation.NewsService.retrofit
import retrofit2.http.GET

interface NewsApi {
    //https://g1.globo.com/rss/g1/
    @GET("g1")
    suspend fun getG1News(): NewsArticle
    
    @GET("g1/mundo")
    suspend fun getG1WorldNews(): NewsArticle
    
    @GET("g1/economia")
    suspend fun getG1FinanceNews(): NewsArticle
}
object NewsService {
    private val retrofit = retrofit2.Retrofit.Builder()
        .baseUrl("https://g1.globo.com/rss/")
        //.addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
        .addConverterFactory(retrofit2.converter.simplexml.SimpleXmlConverterFactory.create())
        .build()

    val api: NewsApi = retrofit.create(NewsApi::class.java)
}