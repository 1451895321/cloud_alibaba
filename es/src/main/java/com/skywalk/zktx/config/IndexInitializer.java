package com.skywalk.zktx.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.indices.CreateIndexRequest;
import co.elastic.clients.elasticsearch.indices.IndexSettings;
import co.elastic.clients.elasticsearch.indices.IndexSettingsAnalysis;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IndexInitializer {

    @Autowired
    private ElasticsearchClient client;

    @PostConstruct
    public void createIndex() throws Exception {
        // 定义索引名称
        String indexName = "articles";

        // 如果索引不存在则创建
        if (!client.indices().exists(e -> e.index(indexName)).value()) {
            client.indices().create(CreateIndexRequest.of(c -> c
                .index(indexName)
                .settings(IndexSettings.of(s -> s
                    .analysis(IndexSettingsAnalysis.of(a -> a
                        .analyzer("ik_analyzer", aa -> aa
                            .custom(ca -> ca
                                .tokenizer("ik_max_word")
                            )
                        )
                    ))
                ))
                .mappings(m -> m
                    .properties("title", p -> p
                        .text(t -> t
                            .analyzer("ik_max_word")
                            .searchAnalyzer("ik_smart")
                        )
                    )
                    .properties("content", p -> p
                        .text(t -> t
                            .analyzer("ik_max_word")
                            .searchAnalyzer("ik_smart")
                        )
                    )
                )
            ));
        }
    }
}