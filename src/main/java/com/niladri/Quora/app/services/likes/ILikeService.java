package com.niladri.Quora.app.services.likes;

import com.niladri.Quora.app.dtos.likes.LikeRequest;
import com.niladri.Quora.app.dtos.likes.LikeResponse;
import reactor.core.publisher.Mono;

public interface ILikeService {
    Mono<LikeResponse> createLike(LikeRequest likeRequest);
    Mono<LikeResponse> countLikesByTargetIdAndTargetType(String targetId, String targetType);
    Mono<LikeResponse> countDisLikesByTargetIdAndTargetType(String targetId, String targetType);
    Mono<LikeResponse> toggleLike(String targetId, String targetType, Boolean isLike);
}
