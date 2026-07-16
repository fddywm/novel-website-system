package com.novel.controller;

import com.novel.entity.Favorite;
import com.novel.service.FavoriteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {
    private final FavoriteService favoriteService;
    public FavoriteController(FavoriteService favoriteService) { this.favoriteService = favoriteService; }

    @GetMapping("/user/{userId}")
    public List<Favorite> getUserFavorites(@PathVariable Long userId) {
        return favoriteService.getUserFavorites(userId);
    }

    @GetMapping("/check")
    public ResponseEntity<Map<String, Boolean>> check(@RequestParam Long userId, @RequestParam Long novelId) {
        return ResponseEntity.ok(Map.of("favorited", favoriteService.isFavorited(userId, novelId)));
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Map<String, Long> request) {
        try {
            Favorite fav = favoriteService.addFavorite(request.get("userId"), request.get("novelId"));
            return ResponseEntity.ok(fav);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> remove(@RequestParam Long userId, @RequestParam Long novelId) {
        favoriteService.removeFavorite(userId, novelId);
        return ResponseEntity.noContent().build();
    }
}
