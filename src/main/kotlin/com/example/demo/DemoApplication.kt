package com.example.demo

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.WebApplicationType
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class DemoApplication {
    @Bean
    fun chatClient(chatClientBuilder: ChatClient.Builder): ChatClient {
        return chatClientBuilder.build()
    }

    @Bean
    fun demo(chatClient: ChatClient, mcpTools: ToolCallbackProvider?): CommandLineRunner {
        return CommandLineRunner { args: Array<String?>? ->
            val response: String? = chatClient
                .prompt("What's the weather like in Paris?")
                .toolCallbacks(mcpTools)
                .call()
                .content()
            println(response)
        }
    }
}

fun main(args: Array<String>) {
	runApplication<DemoApplication>(*args) {
        webApplicationType = WebApplicationType.NONE
    }
}
