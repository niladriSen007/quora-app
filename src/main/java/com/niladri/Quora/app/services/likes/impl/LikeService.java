package com.niladri.Quora.app.services.likes.impl;

import com.niladri.Quora.app.dtos.likes.LikeRequest;
import com.niladri.Quora.app.dtos.likes.LikeResponse;
import com.niladri.Quora.app.repositories.likes.LikeRepository;
import com.niladri.Quora.app.services.likes.ILikeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class LikeService implements ILikeService {

    private final LikeRepository likeRepository;

    @Override
    public Mono<LikeResponse> createLike(LikeRequest likeRequest) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<LikeResponse> countDisLikesByTargetIdAndTargetType(String targetId, String targetType) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<LikeResponse> countLikesByTargetIdAndTargetType(String targetId, String targetType) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Mono<LikeResponse> toggleLike(String targetId, String targetType, Boolean isLike) {
        // TODO Auto-generated method stub
        return null;
    }

}
