package com.niladri.Quora.app.repositories.likes;

import com.niladri.Quora.app.models.likes.Like;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface LikeRepository extends ReactiveMongoRepository<Like,String> {

}
