package com.treinetic.backend.service;

import com.treinetic.backend.dto.TaskDto;
import com.treinetic.backend.entity.Status;
import com.treinetic.backend.entity.Task;
import com.treinetic.backend.repository.TaskRepository;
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

    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map( task ->  mapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    public TaskDto createTask(TaskDto taskDto) {
        Task task = mapper.map(taskDto, Task.class);
        task.setStatus(Status.TO_DO);

        Task saved = taskRepository.save(task);
        return mapper.map(saved, TaskDto.class);
    }
}
