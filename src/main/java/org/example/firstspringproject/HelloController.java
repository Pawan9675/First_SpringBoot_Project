package org.example.firstspringproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import retrofit2.Response;
import java.util.List;


@RestController
public class HelloController {

    // Spring Boot will automatically inject TodoService here!
    @Autowired
    private TodoService todoService;

    @GetMapping("/")
    public String getHome() {
        return "Welcome Home...";
    }

    @GetMapping("/hello")
    public String getHello() {
        return "Hello world!!!";
    }

    @GetMapping("/greet")
    public String greet() {
        return "Hello, stranger!";
    }

    @GetMapping("/time")
    public String getTime() {
        return "Current time: " + java.time.LocalTime.now();
    }


    // 1. Get single todo by ID (already working!)
    @GetMapping("/todo/{id}")
    public Todo getTodo(@PathVariable int id) {
        try {
            // Use Retrofit to call external API
            Response<Todo> response = todoService.getTodoById(id).execute();

            if (response.isSuccessful() && response.body() != null) {
                return response.body();
            } else {
                // Return null if failed (in real app, handle error better)
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 2. NEW: Get ALL todos
    @GetMapping("/todos")
    public List<Todo> getAllTodos() {
        try {
            Response<List<Todo>> response = todoService.getAllTodos().execute();
            if (response.isSuccessful() && response.body() != null) {
                return response.body();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 3. NEW: Get todos by user ID
    @GetMapping("/user/{userId}/todos")
    public List<Todo> getTodosByUser(@PathVariable int userId) {
        try {
            Response<List<Todo>> response = todoService.getTodosByUserId(userId).execute();
            if (response.isSuccessful() && response.body() != null) {
                return response.body();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}