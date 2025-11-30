package com.example.mongodbpoc.repository;

import com.example.mongodbpoc.repository.model.ArticleSearchDocument;
import java.util.List;

public interface ArticleSearchRepositoryCustom {

    List<ArticleSearchDocument> searchFullText(String query, int limit);
}
