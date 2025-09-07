package com.example.demo2.service;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingService {
  @Autowired
  private EmbeddingModel embeddingModel;

  private static double cosine(float[] a, float[] b) {
    double dot = 0.0, na = 0.0, nb = 0.0;
    for (int i = 0; i < a.length; i++) {
      float x = a[i];
      float y = b[i];
      dot += x * y;
      na += x * x;
      nb += y * y;
    }
    return dot / (Math.sqrt(na) * Math.sqrt(nb));
  }

  public void sample1() {
    String s1 = "안녕 나는 애플을 만든 스티브잡스야";
    String s2 = "안녕 나는 페이스북을 만든 주커버그야";
    String s3 = "나는 스티브잡스고 애플를 만들었어 안녕";
    String s4 = "나는 애플과 스티브잡스를 좋아해. 주커버그는 별로야";


    EmbeddingResponse res = embeddingModel.embedForResponse(List.of(s1, s2, s3, s4));
    System.out.println(res);

    float[] v1 = res.getResults().get(0).getOutput();
    float[] v2 = res.getResults().get(1).getOutput();
    float[] v3 = res.getResults().get(2).getOutput();
    float[] v4 = res.getResults().get(3).getOutput();

    double sim1 = cosine(v1, v2);
    double sim2 = cosine(v1, v3);
    double sim3 = cosine(v1, v4);

    System.out.println(sim1 + ", " + sim2 + ", " + sim3);
//    v1 <-> v2 =  0.5
//    v1 <-> v3 =  0.8944271909999159
//    v1 <-> v4 =  0.6708203932499369
  }

  public void sample2() {
    String s1 = "나는 강아지를 좋아한다.";
    String s2 = "나는 고양이를 좋아한다.";
    String s3 = "나는 강아지를 좋아하고 고양이를 좋아한다.";
    String s4 = "나는 강아지를 너무 좋아한다";
    String s5 = "나는 개를 너무 좋아한다";


    EmbeddingResponse res = embeddingModel.embedForResponse(List.of(s1, s2, s3, s4, s5));
    System.out.println(res);

    float[] v1 = res.getResults().get(0).getOutput();
    float[] v2 = res.getResults().get(1).getOutput();
    float[] v3 = res.getResults().get(2).getOutput();
    float[] v4 = res.getResults().get(3).getOutput();
    float[] v5 = res.getResults().get(4).getOutput();

    double sim1 = cosine(v1, v2);
    double sim2 = cosine(v1, v3);
    double sim3 = cosine(v1, v4);
    double sim4 = cosine(v1, v5);

    System.out.println(sim1 + ", " + sim2 + ", " + sim3 + ", " + sim4);

    // 다국어 처리 능력이 좋은 text-embedding-3-large를 사용하면 아래와 같다
    // 0.689031011741824, 0.8591105235821145, 0.885831291631301, 0.7071377752051481
  }
}