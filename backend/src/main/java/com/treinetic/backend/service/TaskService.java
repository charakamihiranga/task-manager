package com.treinetic.backend.service;

import com.treinetic.backend.dto.TaskDto;
import com.treinetic.backend.entity.Status;
import com.treinetic.backend.entity.Task;
import com.treinetic.backend.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final ModelMapper mapper;


    public TaskDto createTask(TaskDto taskDto) {
        Task task = mapper.map(taskDto, Task.class);
        task.setStatus(Status.TO_DO);

        Task saved = taskRepository.save(task);
        return mapper.map(saved, TaskDto.class);
    }

    public TaskDto updateTask(Long id, TaskDto taskDto) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> {
                    return new EntityNotFoundException("Task with id " + id + " not found");
                }
        );
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setStatus(taskDto.getStatus());
        Task updated = taskRepository.save(task);

        return mapper.map(updated, TaskDto.class);
    }

    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Task with id " + id + " not found")
        );
        taskRepository.delete(task);
    }


    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map( task ->  mapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    public TaskDto getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Task with id " + id + " not found")
        );
        return mapper.map(task, TaskDto.class);
    }
}
