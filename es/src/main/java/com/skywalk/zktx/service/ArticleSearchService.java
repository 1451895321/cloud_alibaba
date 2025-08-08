package com.skywalk.zktx.service;

import cn.hutool.core.util.ObjectUtil;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Highlight;
import co.elastic.clients.elasticsearch.core.search.HighlightField;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.skywalk.zktx.domain.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ArticleSearchService {

    @Autowired
    private ElasticsearchClient client;

    /**
     * 搜索文章（支持高亮）
     * @param keyword 关键词
     * @param page 页码
     * @param size 每页数量
     */
    public List<Article> searchArticles(String keyword, int page, int size) throws IOException {
        // 高亮配置
        Highlight highlight = Highlight.of(h -> h
            .fields("title", HighlightField.of(hf -> hf))
            .fields("content", HighlightField.of(hf -> hf))
            .preTags("<em class='highlight'>")
            .postTags("</em>")
        );

        // 构建查询请求
        SearchRequest request = SearchRequest.of(s -> s
            .index("articles")
            .query(q -> q
                .bool(b -> b
                    .should(sh -> sh
                        .match(m -> m
                            .field("title")
                            .query(keyword)
                            .analyzer("ik_smart")
                        )
                    )
                    .should(sh -> sh
                        .match(m -> m
                            .field("content")
                            .query(keyword)
                            .analyzer("ik_smart")
                        )
                    )
                )
            )
            .highlight(highlight)
            .from((page - 1) * size)
            .size(size)
        );

        // 执行查询
        SearchResponse<Article> response = client.search(request, Article.class);

        // 处理高亮结果
        return response.hits().hits().stream()
            .map(hit -> {
                Article article = hit.source();
                article.setId(hit.id());
                // 替换高亮字段
                if (hit.highlight() != null) {
                    if(ObjectUtil.isNotEmpty(hit.highlight().get("title"))){
                        hit.highlight().get("title").forEach(v -> article.setTitle(v));
//                        article.setHighlightTitle(hit.highlight().get("title"));
                    }
                    if(ObjectUtil.isNotEmpty(hit.highlight().get("content"))){
                        hit.highlight().get("content").forEach(v -> article.setContent(v));
//                        article.setHighlightContent(hit.highlight().get("content"));
                    }
                }
                return article;
            })
            .collect(Collectors.toList());
    }
}