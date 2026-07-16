package com.novel.service;

import com.novel.entity.Novel;
import com.novel.repository.NovelRepository;
import com.novel.repository.ChapterRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NovelService {
    private final NovelRepository novelRepository;
    private final ChapterRepository chapterRepository;
    public NovelService(NovelRepository nr, ChapterRepository cr) { this.novelRepository = nr; this.chapterRepository = cr; }

    public List<Novel> findAll() { return novelRepository.findAll(); }
    public Novel findById(Long id) {
        return novelRepository.findById(id).orElseThrow(() -> new RuntimeException("Novel not found"));
    }
    public Novel save(Novel novel) { return novelRepository.save(novel); }
    public Novel update(Long id, Novel novel) {
        Novel existing = findById(id);
        existing.setTitle(novel.getTitle());
        existing.setAuthor(novel.getAuthor());
        existing.setDescription(novel.getDescription());
        existing.setCategory(novel.getCategory());
        existing.setStatus(novel.getStatus());
        existing.setCoverImage(novel.getCoverImage());
        return novelRepository.save(existing);
    }
    public void delete(Long id) { novelRepository.deleteById(id); }
    public List<Novel> search(String keyword) { return novelRepository.findByTitleContaining(keyword); }
    public List<Novel> findByCategory(Long categoryId) { return novelRepository.findByCategoryId(categoryId); }
}
