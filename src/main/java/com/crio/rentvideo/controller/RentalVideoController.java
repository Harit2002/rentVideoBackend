package com.crio.rentvideo.controller;

import com.crio.rentvideo.entity.RentalVideo;
import com.crio.rentvideo.entity.User;
import com.crio.rentvideo.service.RentalVideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rentals")
@RequiredArgsConstructor
public class RentalVideoController {
    private final RentalVideoService rentalService;

    @PostMapping("/videos/{videoId}/rent")
    @PreAuthorize("hasRole('CUSTOMER') or hasRole('ADMIN')")
    public ResponseEntity<RentalVideo> rentVideo(@PathVariable Long videoId, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return ResponseEntity.ok(rentalService.rentVideo(user.getId(), videoId));
    }

    @PostMapping("/videos/{videoId}/return")
    @PreAuthorize("hasRole('CUSTOMER') or hasRole('ADMIN')")
    public ResponseEntity<RentalVideo> returnVideo(@PathVariable Long videoId, Authentication auth) {
        User user = (User) auth.getPrincipal();
        return ResponseEntity.ok(rentalService.returnVideo(user.getId(), videoId));
    }
}
