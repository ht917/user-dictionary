package com.example.demo;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DictionaryController {

    private final JdbcTemplate jdbc;

    public DictionaryController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // R：単語を一覧表示
    @GetMapping("/")
    public String list(
            Model model,
            @RequestParam(required = false) String status) {

        List<Map<String, Object>> words = jdbc.queryForList(
            "SELECT id, word FROM dictionary_words ORDER BY id"
        );
        model.addAttribute("words", words);
        model.addAttribute("status", status);
        return "index";
    }

    // C：単語を登録
    @PostMapping("/add")
    public String add(@RequestParam String word) {
        jdbc.update(
            "INSERT INTO dictionary_words (word) VALUES (?)",
            word
        );
        return "redirect:/?status=added#list";
    }

    // U：単語を変更
    @PostMapping("/edit")
    public String edit(@RequestParam int id, @RequestParam String word) {
        jdbc.update(
            "UPDATE dictionary_words SET word = ? WHERE id = ?",
            word, id
        );
        return "redirect:/?status=updated#list";
    }

    // D：単語を削除
    @PostMapping("/delete")
    public String delete(@RequestParam int id) {
        jdbc.update(
            "DELETE FROM dictionary_words WHERE id = ?",
            id
        );
        return "redirect:/?status=deleted#list";
    }
}