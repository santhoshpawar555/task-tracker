package com.san.service;

import com.san.dto.TaskRequestDto;
import com.san.entity.Status;
import com.san.entity.Task;
import com.san.entity.User;
import com.san.repo.TaskRepository;
import com.san.repo.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService{

    @Autowired
    private Userrepository userRepository;


    private TaskRepository repository;

    TaskServiceImpl(TaskRepository theRepository){

        repository = theRepository;
    }


    @Override
    public Task createTask(Long userId, TaskRequestDto taskRequestDto) {

        Optional<User> user = userRepository.findById(userId);
        User theUser = null;
        if(user.isPresent()){
            theUser = user.get();
        }else {
            throw new RuntimeException("did not find User Id - "+userId);
        }
        Task task = new Task();
        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescription());
        task.setStatus(taskRequestDto.getStatus() != null ? taskRequestDto.getStatus() : Status.PENDING);
        task.setDueDate(taskRequestDto.getDueDate());
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        task.setUser(theUser);
        return repository.save(task);
    }

    @Override
    public Task updateTask(Long taskId, Long userId, TaskRequestDto taskRequestDto) {
        Task task = repository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Did not find Task Id - " + taskId));
Long theUserId = task.getUser().getId();

        if (task.getUser() == null || !theUserId.equals(userId)) {
            throw new RuntimeException("Not authorized to update this task");
        }


        if (taskRequestDto.getTitle() != null) {
            task.setTitle(taskRequestDto.getTitle());
        }
        if (taskRequestDto.getDescription() != null) {
            task.setDescription(taskRequestDto.getDescription());
        }
        if (taskRequestDto.getStatus() != null) {
            task.setStatus(taskRequestDto.getStatus());
        }
        if (taskRequestDto.getDueDate() != null) {
            task.setDueDate(taskRequestDto.getDueDate());
        }

           task.setUpdatedAt(LocalDateTime.now());



        return repository.save(task);
    }

    @Override
    public List<Task> getTasks(Long userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public Task getTaskById(Long taskId, Long userId) {
      Task task = repository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Did not find Task Id - " + taskId));
        if (task.getUser() == null || !Objects.equals(task.getUser().getId(), userId)) {
            throw new RuntimeException("Not authorized to view this task");
        }
        return task;
    }

    @Override
    public void deleteTask(Long taskId, Long userId) {

        Task task = repository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Did not find Task Id - " + taskId));
       // Long theUserId = task.getUser().getId();

        if (task.getUser() == null || !Objects.equals(task.getUser().getId(), userId)) {
            throw new RuntimeException("Not authorized to delete this task");
        }


      /**  if (task.getUser() == null || !task.getUser().getId().equals(userId)) {

            //if (task.getUser() == null || !theUserId.equals(userId)) {
            throw new RuntimeException("Not authorized to delete this task");
        } **/

         repository.delete(task);
    }


}
