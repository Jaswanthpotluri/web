package com.example.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/data")
public class WebApplication {

	private final List<Data> myList = new ArrayList<>();

	@GetMapping
	public List<Data> getAll() {
		return myList;
	}

	@GetMapping("/{index}")
	public Data getByIndex(@PathVariable int index) {
		return myList.get(index);
	}

	@PostMapping
	public Data addData(@RequestBody Data data) {
		myList.add(data);
		return data;
	}

	public static void main(String[] args) {
		SpringApplication.run(WebApplication.class, args);
	}
}