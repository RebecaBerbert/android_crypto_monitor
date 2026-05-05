package com.github.br.fiap.crypto_monitor.service

import com.github.br.fiap.crypto_monitor.model.TickerResponse
import com.github.br.fiap.crypto_monitor.service.MercadoBitcoinService
import retrofit2.Response
import retrofit2.http.GET

interface MercadoBitcoinService {

    @GET("api/BTC/ticker/")
    suspend fun getTicker(): Response<TickerResponse>
}