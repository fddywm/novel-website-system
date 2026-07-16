package com.novel.repository;

import com.novel.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUserId(Long userId);
    Optional<Favorite> findByUserIdAndNovelId(Long userId, Long novelId);
    boolean existsByUserIdAndNovelId(Long userId, Long novelId);
    void deleteByUserIdAndNovelId(Long userId, Long novelId);
}
