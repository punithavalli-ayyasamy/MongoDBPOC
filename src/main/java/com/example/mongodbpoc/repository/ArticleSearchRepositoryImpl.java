package com.example.mongodbpoc.repository;

import com.example.mongodbpoc.config.SearchProperties;
import com.example.mongodbpoc.repository.model.ArticleSearchDocument;
import java.util.List;
import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.stereotype.Repository;

@Repository
public class ArticleSearchRepositoryImpl implements ArticleSearchRepositoryCustom {

    private final MongoTemplate mongoTemplate;
    private final SearchProperties searchProperties;

    public ArticleSearchRepositoryImpl(MongoTemplate mongoTemplate, SearchProperties searchProperties) {
        this.mongoTemplate = mongoTemplate;
        this.searchProperties = searchProperties;
    }

    @Override
    public List<ArticleSearchDocument> searchFullText(String query, int limit) {
        int effectiveLimit = limit > 0 ? limit : searchProperties.getDefaultLimit();
        AggregationOperation searchStage = context -> new Document("$search",
                new Document("index", searchProperties.getFulltextIndex()).append("text",
                        new Document("query", query).append("path",
                                new Document("wildcard", "*"))));

        AggregationOperation addFieldsStage = context -> new Document("$addFields",
                new Document("score", new Document("$meta", "searchScore")));

        Aggregation aggregation = Aggregation.newAggregation(searchStage, addFieldsStage,
                Aggregation.limit(effectiveLimit));

        AggregationResults<ArticleSearchDocument> results = mongoTemplate.aggregate(aggregation,
                "articles", ArticleSearchDocument.class);
        return results.getMappedResults();
    }
}
