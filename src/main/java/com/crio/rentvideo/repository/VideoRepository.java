package com.crio.rentvideo.repository;

import java.util.List;

import com.crio.rentvideo.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByAvailableTrue();
}
