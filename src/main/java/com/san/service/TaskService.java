package com.san.service;

import com.san.dto.TaskRequestDto;
import com.san.entity.Task;

import java.util.List;

public interface TaskService {



    Task createTask(Long userId, TaskRequestDto taskRequestDto);

    Task updateTask(Long taskId, Long userId, TaskRequestDto taskRequestDto);

    List<Task> getTasks(Long userId);

    Task getTaskById(Long taskId, Long userId);

    void deleteTask(Long taskId, Long userId);


}
