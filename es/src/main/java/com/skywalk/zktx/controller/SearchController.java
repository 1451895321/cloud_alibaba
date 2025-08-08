package com.skywalk.zktx.controller;

import com.skywalk.zktx.domain.Article;
import com.skywalk.zktx.service.ArticleSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Controller
public class SearchController {

    @Autowired
    private ArticleSearchService articleSearchService;

    @GetMapping("/searchArticles")
    public String searchArticles(
        @RequestParam("keyword") String keyword,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int size,
        Model model
    ) throws Exception {
        model.addAttribute("articles", articleSearchService.searchArticles(keyword, page, size));
        model.addAttribute("keyword", keyword);
        return "search-results";
    }


    @GetMapping("/search")
    @ResponseBody
    public List<Article> search(@RequestParam("keyword")  String keyword) throws IOException {
        List<Article> articles = articleSearchService.searchArticles(keyword, 1, 20);
        return articles;
    }
}