package com.san.controller;


import com.san.auth.UserPrinciples;
import com.san.dto.TaskRequestDto;
import com.san.entity.Task;
import com.san.service.TaskServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tasks")
public class TaskController {

    @Autowired
    private TaskServiceImpl taskService ;

    private Long getCurrentUserId() {
        // Assuming you store userId inside your CustomUserDetails
        UserPrinciples principal =(UserPrinciples)
                SecurityContextHolder.getContext().getAuthentication().getPrincipal();
       // return principal.getId();
        return principal.getId();

    }
    @PostMapping("create")
    public Task createTask(@RequestBody TaskRequestDto taskRequestDto){

        Long userId = getCurrentUserId();
        return taskService.createTask(userId,taskRequestDto) ;
    }

    @GetMapping("{taskId}")
    public Task getTask(@PathVariable Long taskId){

        Long userId = getCurrentUserId();

        return taskService.getTaskById(taskId,userId);

    }

    @GetMapping("allTasks")
    public List<Task> getTasks(){
        Long userId = getCurrentUserId();

        return taskService.getTasks(userId);

    }

    @PutMapping("{taskId}")
    public Task updateTask(@RequestBody TaskRequestDto taskRequestDto,
                            @PathVariable Long taskId){

        Long userId = getCurrentUserId();

        return taskService.updateTask(taskId,userId,taskRequestDto);

    }
    @DeleteMapping("{taskId}")
    public void deleteTask( @PathVariable Long taskId){

        Long userId = getCurrentUserId();
        taskService.deleteTask(taskId,userId);

    }


}
