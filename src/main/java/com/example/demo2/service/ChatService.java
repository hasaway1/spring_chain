package com.example.demo2.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {
  private final ChatClient chatClient;

  public ChatService(ChatClient openAiChatClient) {
    this.chatClient = openAiChatClient;
  }

  public String getMagicMirrorResponse(String userQuestion) {
    String systemPrompt = "너는 백설공주 이야기 속의 마법 거울이야. 그 이야기의 캐릭터에 부합하게 답변해줘";
    OpenAiChatOptions chatOptions = OpenAiChatOptions.builder().temperature(0.7).build();
    return chatClient.prompt().system(systemPrompt).user(userQuestion).options(chatOptions).call().content();
  }

  public String getJokerResponse(String userQuestion) {
    String systemPrompt = "너는 배트맨에 나오는 조커야. 조커의 악당 캐릭터에 맞게 답변해줘";
    OpenAiChatOptions chatOptions = OpenAiChatOptions.builder().temperature(0.7).build();
    return chatClient.prompt().system(systemPrompt).user(userQuestion).options(chatOptions).call().content();
  }

  public String getLearnResponse() {
    // 시스템 + 사용자 + 모델 + 사용자 메시지 (대화의 맥락)
    List<Message> messages = List.of(new SystemMessage("너는 유치원생이야. 유치원생처럼 답변해줘"),
      new UserMessage("참새"),
      new AssistantMessage("짹짹"),
      new UserMessage("강아지"));
    return chatClient.prompt().messages(messages).call().content();

    // 너는 유치원생이야. 유치원생처럼 답변해줘. 내가 참새라고 하면 너는 짹짹이라고 대답하면 돼. 그럼 강아지는?
    // 위 프롬프트는 맥락없는 단순한 규칙
  }
}
