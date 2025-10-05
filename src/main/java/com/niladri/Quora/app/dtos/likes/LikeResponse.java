package com.niladri.Quora.app.dtos.likes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LikeResponse {

    private String id;
    private String targetId;
    private String targetType;
    private Boolean isLike;
    private LocalDateTime createdAt;
}
