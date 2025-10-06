package com.niladri.Quora.app.repositories.elasticsearch;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.niladri.Quora.app.models.elasticsearch.QuestionElasticDocument;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionElasticRepository extends ElasticsearchRepository<QuestionElasticDocument, String> {
    List<QuestionElasticDocument> findByTitleContainingOrContentContaining(String title, String content);
}
