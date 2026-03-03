package org.example.firstspringproject;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import java.util.List;

public interface TodoService {

    // 1. Get a single todo by ID
    @GET("/todos/{id}")
    Call<Todo> getTodoById(@Path("id") int id);

    // 2. Get ALL todos (returns a list)
    @GET("/todos")
    Call<List<Todo>> getAllTodos();

    // 3. Get all todos for a specific user
    @GET("/users/{userId}/todos")
    Call<List<Todo>> getTodosByUserId(@Path("userId") int userId);
}