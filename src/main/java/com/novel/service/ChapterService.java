package com.novel.service;

import com.novel.entity.Chapter;
import com.novel.entity.Novel;
import com.novel.repository.ChapterRepository;
import com.novel.repository.NovelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ChapterService {
    private final ChapterRepository chapterRepository;
    private final NovelRepository novelRepository;
    public ChapterService(ChapterRepository cr, NovelRepository nr) { this.chapterRepository = cr; this.novelRepository = nr; }

    public List<Chapter> getChapters(Long novelId) {
        return chapterRepository.findByNovelIdOrderByChapterNumberAsc(novelId);
    }
    public Chapter findById(Long id) {
        return chapterRepository.findById(id).orElseThrow(() -> new RuntimeException("Chapter not found"));
    }
    @Transactional
    public Chapter save(Chapter chapter) {
        Novel novel = novelRepository.findById(chapter.getNovel().getId())
            .orElseThrow(() -> new RuntimeException("Novel not found"));
        chapter.setNovel(novel);
        Chapter saved = chapterRepository.save(chapter);
        novel.setChapterCount((long) chapterRepository.findByNovelIdOrderByChapterNumberAsc(novel.getId()).size());
        novelRepository.save(novel);
        return saved;
    }
    public Chapter update(Long id, Chapter chapter) {
        Chapter existing = findById(id);
        existing.setTitle(chapter.getTitle());
        existing.setContent(chapter.getContent());
        existing.setChapterNumber(chapter.getChapterNumber());
        return chapterRepository.save(existing);
    }
    public void delete(Long id) { chapterRepository.deleteById(id); }
}
