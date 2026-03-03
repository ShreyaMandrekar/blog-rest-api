package com.example.demo.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Blog;
import com.example.demo.service.Blogservice;

@RestController
public class BlogController {

	@Autowired
	private Blogservice blogservice;
	
	@PostMapping("/blog")
	public String addBlog(@RequestBody Blog blog)
	{
		blogservice.addBlog(blog);
		return "Blog added........";
	}
	
	@GetMapping("/blogs")
	public List<Blog> findAllBlog(Principal principal)
	{
		return blogservice.findAllBlog(principal);
	}
	
	
	@PutMapping("/blogs/{id}")
	public ResponseEntity<String> updateBlogById(@RequestBody Blog blog,@PathVariable("id") int id)
	{
	return blogservice.updateBlogById(blog, id);
    }

	
	@DeleteMapping("/blogs/{id}")
	public String deleteBlogById(@PathVariable("id") int id)
	{
		return blogservice.deleteBlogById(id);
	}

	
}
