package com.job.HireHub.repository;

import java.util.List;

import com.job.HireHub.model.JobPost;

public interface SearchRepository {

    List<JobPost> findByText(String text);

}
