package com.crio.rentvideo.service;

import com.crio.rentvideo.entity.RentalVideo;
import com.crio.rentvideo.entity.User;
import com.crio.rentvideo.entity.Video;
import com.crio.rentvideo.repository.RentalVideoRepository;
import com.crio.rentvideo.repository.UserRepository;
import com.crio.rentvideo.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RentalVideoService {
    private final RentalVideoRepository rentalRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public RentalVideo rentVideo(Long userId, Long videoId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (rentalRepository.countByUserAndReturnedFalse(user) >= 2) {
            throw new RuntimeException("User already has 2 active rentals");
        }

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        RentalVideo rental = new RentalVideo();
        rental.setUser(user);
        rental.setVideo(video);
        rental.setRentedAt(LocalDateTime.now());
        rental.setReturned(false);

        return rentalRepository.save(rental);
    }

    public RentalVideo returnVideo(Long userId, Long videoId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        RentalVideo rental = rentalRepository.findByUserAndReturnedFalse(user).stream()
                .filter(r -> r.getVideo().getId().equals(videoId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No active rental found for this video"));

        rental.setReturned(true);
        rental.setReturnedAt(LocalDateTime.now());
        return rentalRepository.save(rental);
    }
}
