package com.example.demo2;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ChatClientConfig {

  @Bean
  public ChatClient openAiChatClient(OpenAiChatModel model) {
    System.out.println(ChatClient.builder(model).build());
    return ChatClient.builder(model).build();
  }

//  @Bean
//  public ChatClient geminiChatClient(VertexAiGeminiChatModel model) {
//    System.out.println(ChatClient.builder(model).build());
//    return ChatClient.builder(model).build();
//  }
}