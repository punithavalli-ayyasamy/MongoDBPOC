package com.example.mongodbpoc.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("mongodb.search")
public class SearchProperties {

    private String fulltextIndex = "articleTextIndex";
    private String vectorIndex = "articleVectorIndex";
    private String vectorPath = "embedding";
    private Integer vectorNumCandidates = 100;
    private Integer defaultLimit = 10;

    public String getFulltextIndex() {
        return fulltextIndex;
    }

    public void setFulltextIndex(String fulltextIndex) {
        this.fulltextIndex = fulltextIndex;
    }

    public String getVectorIndex() {
        return vectorIndex;
    }

    public void setVectorIndex(String vectorIndex) {
        this.vectorIndex = vectorIndex;
    }

    public String getVectorPath() {
        return vectorPath;
    }

    public void setVectorPath(String vectorPath) {
        this.vectorPath = vectorPath;
    }

    public Integer getVectorNumCandidates() {
        return vectorNumCandidates;
    }

    public void setVectorNumCandidates(Integer vectorNumCandidates) {
        this.vectorNumCandidates = vectorNumCandidates;
    }

    public Integer getDefaultLimit() {
        return defaultLimit;
    }

    public void setDefaultLimit(Integer defaultLimit) {
        this.defaultLimit = defaultLimit;
    }
}
