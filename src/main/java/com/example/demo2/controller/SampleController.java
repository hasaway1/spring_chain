package com.example.demo2.controller;

import com.example.demo2.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SampleController {
  @Autowired
  private ChatService service;

  @GetMapping("/mirror")
  public ResponseEntity<String> mirrorChat(String question) {
    return ResponseEntity.ok(service.getMagicMirrorResponse(question));
  }

  @GetMapping("/joker")
  public ResponseEntity<String> jokerChat(String question) {
    return ResponseEntity.ok(service.getJokerResponse(question));
  }

  @GetMapping("/learn")
  public ResponseEntity<String> learnChat() {
    return ResponseEntity.ok(service.getLearnResponse());
  }
}
