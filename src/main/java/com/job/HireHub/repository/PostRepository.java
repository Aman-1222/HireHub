package com.job.HireHub.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.job.HireHub.model.JobPost;

public interface PostRepository extends MongoRepository<JobPost,String>
{

}
