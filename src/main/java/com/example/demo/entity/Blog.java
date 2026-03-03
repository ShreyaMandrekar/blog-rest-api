package com.example.demo.entity;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Blog {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String description;
private String username;
@CreationTimestamp
private String date;
public Blog() {
	super();
	// TODO Auto-generated constructor stub
}
public Blog(String name, String description, String username, String date) {
	super();
	this.name = name;
	this.description = description;
	this.username = username;
	this.date = date;
}
public Blog(int id, String name, String description, String username, String date) {
	super();
	this.id = id;
	this.name = name;
	this.description = description;
	this.username = username;
	this.date = date;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
@Override
public String toString() {
	return "Blog [id=" + id + ", name=" + name + ", description=" + description + ", username=" + username + ", date="
			+ date + "]";
}

}
