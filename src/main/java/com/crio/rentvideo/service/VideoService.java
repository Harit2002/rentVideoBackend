package com.crio.rentvideo.service;

import java.util.List;

import com.crio.rentvideo.dto.request.VideoRequest;
import com.crio.rentvideo.entity.Video;
import com.crio.rentvideo.exception.NotFoundException;
import com.crio.rentvideo.repository.VideoRepository;
import org.springframework.stereotype.Service;

@Service
public class VideoService {
    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public List<Video> listAvailable() {
        return videoRepository.findByAvailableTrue();
    }

    public Video create(VideoRequest req) {
        Video v = new Video();
        v.setTitle(req.getTitle());
        v.setDirector(req.getDirector());
        v.setGenre(req.getGenre());
        v.setAvailable(req.getAvailable() == null || req.getAvailable());
        return videoRepository.save(v);
    }

    public Video update(Long id, VideoRequest req) {
        Video v = videoRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "Video not found"));
        v.setTitle(req.getTitle());
        v.setDirector(req.getDirector());
        v.setGenre(req.getGenre());
        if (req.getAvailable() != null) v.setAvailable(req.getAvailable());
        return videoRepository.save(v);
    }

    public void delete(Long id) {
        if (!videoRepository.existsById(id)) throw new NotFoundException("Video not found");
        videoRepository.deleteById(id);
    }
}
