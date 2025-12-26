package com.job.HireHub.controller;



import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.job.HireHub.model.JobPost;
import com.job.HireHub.repository.PostRepository;
import com.job.HireHub.repository.SearchRepository;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class PostController
{

    @Autowired
    PostRepository repo;

    @Autowired
    SearchRepository srepo;


	@GetMapping("/")
	public void redirect(HttpServletResponse response) throws IOException {
	    response.sendRedirect("/swagger-ui/index.html");
	}

    @GetMapping("/allPosts")
    public List<JobPost> getAllPosts()
    {
        return repo.findAll();
    }

    @GetMapping("/posts/{text}")
    public List<JobPost> search(@PathVariable String text)
    {
        return srepo.findByText(text);
    }

    @PostMapping("/post")
    public JobPost addPost(@RequestBody JobPost post)
    {
        return repo.save(post);
    }


}