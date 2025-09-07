package com.example.demo2;

import com.example.demo2.service.EmbeddingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmbeddingServiceTest {
  @Autowired
  private EmbeddingService service;

  //@Test
  public void test1() {
    service.sample1();
  }

//  TF-IDF 같은 전통 기법 → 표면적 단어 일치 위주라서 "개" ≠ "강아지"로 처리.
//
//  최신 임베딩 모델(OpenAI 3-large) → 의미 공간에서 동의어를 가깝게 배치하기 때문에 "개"와 "강아지"를 거의 같은 방향으로 인식.
//
//👉 결론:
//  코사인 유사도는 여전히 단순히 “벡터 방향”을 비교하는 수학적 도구일 뿐이지만,
//  임베딩 모델이 얼마나 잘 학습되었는지에 따라 “문맥적/의미적 가까움”이 표현되는 정도가 크게 달라집니다.
  @Test
  public void test2() {
    service.sample2();
  }


}
