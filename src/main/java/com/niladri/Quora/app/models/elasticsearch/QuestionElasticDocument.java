package com.niladri.Quora.app.models.elasticsearch;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Document(indexName = "questions")
public class QuestionElasticDocument {
  @Id
  private String id;
  private String title;
  private String content;
}
