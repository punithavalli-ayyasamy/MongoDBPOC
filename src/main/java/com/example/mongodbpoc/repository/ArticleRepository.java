package com.example.mongodbpoc.repository;

import com.example.mongodbpoc.domain.Article;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends MongoRepository<Article, String>, ArticleSearchRepositoryCustom {
}
