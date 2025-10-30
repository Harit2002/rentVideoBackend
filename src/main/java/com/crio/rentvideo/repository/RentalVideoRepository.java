package com.crio.rentvideo.repository;

import com.crio.rentvideo.entity.RentalVideo;
import com.crio.rentvideo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentalVideoRepository extends JpaRepository<RentalVideo, Long> {
    long countByUserAndReturnedFalse(User user);
    List<RentalVideo> findByUserAndReturnedFalse(User user);
}
