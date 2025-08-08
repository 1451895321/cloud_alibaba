package com.skywalk.zktx.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import com.skywalk.zktx.domain.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestData implements CommandLineRunner {

    @Autowired
    private ElasticsearchClient client;

    @Override
    public void run(String... args) throws Exception {
//        client.index(i -> i
//            .index("articles")
//            .id("1")
//            .document(new Article("1", "Spring Boot教程", "Spring Boot是一个快速开发框架",null,null))
//        );
//        client.index(i -> i
//            .index("articles")
//            .id("2")
//            .document(new Article("2", "Elasticsearch入门", "Elasticsearch是一个分布式搜索和分析引擎",null,null))
//        );
//        client.index(i -> i
//            .index("articles")
//            .id("3")
//            .document(new Article("3", "Elasticsearch教学", "Elasticsearch是一个分布式搜索和分析引擎",null,null))
//        );
//        client.index(i -> i
//            .index("articles")
//            .id("4")
//            .document(new Article("4", "Elasticsearch入门", "Elasticsearch是一个分布式搜索和分析引擎",null,null))
//        );
    }
}