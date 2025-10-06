package com.project.taskmanagement.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.taskmanagement.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

	List<Task> findByUsers_Id(long usersId);


}
