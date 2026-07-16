package com.novel.repository;

import com.novel.entity.Novel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NovelRepository extends JpaRepository<Novel, Long> {
    List<Novel> findByCategoryId(Long categoryId);
    List<Novel> findByTitleContaining(String keyword);
    List<Novel> findByStatus(String status);
}
