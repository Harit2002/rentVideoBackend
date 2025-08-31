package com.crio.rentvideo.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter
public class VideoRequest {
    @NotBlank private String title;
    @NotBlank private String director;
    @NotBlank private String genre;
    private Boolean available;
}
