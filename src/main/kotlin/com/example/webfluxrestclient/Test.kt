package com.example.webfluxrestclient

import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

@Component
class Test(
     val restClientBuilder: RestClient.Builder
) {
}