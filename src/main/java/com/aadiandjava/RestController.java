package com.aadiandjava;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;

@org.springframework.web.bind.annotation.RestController
public class RestController {

	HashOperations<String, Integer, User> hops;
	
	public RestController(RedisTemplate<String, User> redisTemplate) {
		
		hops = redisTemplate.opsForHash();
		// TODO Auto-generated constructopor stub
	}
	
	@PostMapping("/store")
	public String save(@RequestBody User user)
	{
		hops.put("Persons", user.getId(), user);
		
		return "Success";
	}
	
	@GetMapping("/user/{id}")
	public User get(@PathVariable int id)
	{
		User user = hops.get("Persons", id);
		
		return user;
		
	}
	
	@GetMapping("/users")
	public List<User> getall()
	{
		return hops.values("Persons");
	}
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id)
	{
		hops.delete("Persons", id);
		
		return "deleted";
	}
}
