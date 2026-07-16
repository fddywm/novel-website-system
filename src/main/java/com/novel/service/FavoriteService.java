package com.novel.service;

import com.novel.entity.Favorite;
import com.novel.entity.Novel;
import com.novel.entity.User;
import com.novel.repository.FavoriteRepository;
import com.novel.repository.NovelRepository;
import com.novel.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FavoriteService {
    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final NovelRepository novelRepository;
    public FavoriteService(FavoriteRepository fr, UserRepository ur, NovelRepository nr) {
        this.favoriteRepository = fr; this.userRepository = ur; this.novelRepository = nr;
    }

    public List<Favorite> getUserFavorites(Long userId) { return favoriteRepository.findByUserId(userId); }
    public boolean isFavorited(Long userId, Long novelId) {
        return favoriteRepository.existsByUserIdAndNovelId(userId, novelId);
    }
    public Favorite addFavorite(Long userId, Long novelId) {
        if (favoriteRepository.existsByUserIdAndNovelId(userId, novelId)) {
            throw new RuntimeException("Already favorited");
        }
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Novel novel = novelRepository.findById(novelId).orElseThrow(() -> new RuntimeException("Novel not found"));
        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setNovel(novel);
        return favoriteRepository.save(favorite);
    }
    public void removeFavorite(Long userId, Long novelId) {
        favoriteRepository.deleteByUserIdAndNovelId(userId, novelId);
    }
}
