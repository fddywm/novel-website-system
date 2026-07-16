package com.novel.controller;

import com.novel.entity.Chapter;
import com.novel.service.ChapterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/novels/{novelId}/chapters")
public class ChapterController {
    private final ChapterService chapterService;
    public ChapterController(ChapterService chapterService) { this.chapterService = chapterService; }

    @GetMapping
    public List<Chapter> getChapters(@PathVariable Long novelId) {
        return chapterService.getChapters(novelId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chapter> getById(@PathVariable Long id) {
        return ResponseEntity.ok(chapterService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Chapter> create(@PathVariable Long novelId, @RequestBody Chapter chapter) {
        chapter.setNovel(new com.novel.entity.Novel());
        chapter.getNovel().setId(novelId);
        return ResponseEntity.ok(chapterService.save(chapter));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chapter> update(@PathVariable Long id, @RequestBody Chapter chapter) {
        return ResponseEntity.ok(chapterService.update(id, chapter));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        chapterService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
