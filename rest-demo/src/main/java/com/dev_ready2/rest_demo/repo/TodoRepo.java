package com.dev_ready2.rest_demo.repo;

import com.dev_ready2.rest_demo.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepo extends JpaRepository<TodoItem, Long> {
}
