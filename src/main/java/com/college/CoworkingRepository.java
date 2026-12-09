package com.college;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface CoworkingRepository extends MongoRepository<Coworking, String> {
}