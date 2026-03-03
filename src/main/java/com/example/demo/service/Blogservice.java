package com.example.demo.service;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Blog;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repo.Blogrepo;

@Service
public class Blogservice {

	@Autowired
	private Blogrepo blogrepo;
	
	public void addBlog(Blog blog) {
		blogrepo.save(blog);
	}
	public List<Blog> findAllBlog(Principal principal)
	{
		if(principal.getName().equals("admin")) {
		return blogrepo.findAll();
		}
		else
		{
			return blogrepo.findByUsername(principal.getName());
		}
		}
	
	public ResponseEntity<String> updateBlogById(Blog blog , int id)
	{
		Blog b = blogrepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Blog not found with id: " + id)
		        );
		if(b==null)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("invalid id");
		}
		
		else
		{
			b.setName(blog.getName());
			b.setDescription(blog.getDescription());
			blogrepo.save(b);
			return ResponseEntity.status(HttpStatus.CREATED).body("Blog update successfully....");
		}
	}
		
	public String deleteBlogById(int id)
	{
	    Blog blog = blogrepo.findById(id) .orElseThrow(() ->  new ResourceNotFoundException("Blog not found with id: " + id)
	            );

	    blogrepo.delete(blog);
	    return "Blog deleted successfully";
	}
	}

