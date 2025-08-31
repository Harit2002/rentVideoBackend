package com.crio.rentvideo.controller;

import com.crio.rentvideo.dto.request.VideoRequest;
import com.crio.rentvideo.entity.Video;
import com.crio.rentvideo.service.VideoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    // Private: any authenticated user can view available videos
    @GetMapping
    public ResponseEntity<List<Video>> listAvailable() {
        return ResponseEntity.ok(videoService.listAvailable());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Video> create(@Valid @RequestBody VideoRequest req) {
        return ResponseEntity.ok(videoService.create(req));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Video> update(@PathVariable Long id, @Valid @RequestBody VideoRequest req) {
        return ResponseEntity.ok(videoService.update(id, req));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        videoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
