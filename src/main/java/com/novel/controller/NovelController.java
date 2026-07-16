package com.novel.controller;

import com.novel.entity.Novel;
import com.novel.service.NovelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/novels")
public class NovelController {
    private final NovelService novelService;
    public NovelController(NovelService novelService) { this.novelService = novelService; }

    @GetMapping
    public List<Novel> getAll() { return novelService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Novel> getById(@PathVariable Long id) {
        return ResponseEntity.ok(novelService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Novel> create(@RequestBody Novel novel) {
        return ResponseEntity.ok(novelService.save(novel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Novel> update(@PathVariable Long id, @RequestBody Novel novel) {
        return ResponseEntity.ok(novelService.update(id, novel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        novelService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Novel> search(@RequestParam String keyword) {
        return novelService.search(keyword);
    }

    @GetMapping("/category/{categoryId}")
    public List<Novel> byCategory(@PathVariable Long categoryId) {
        return novelService.findByCategory(categoryId);
    }
}
