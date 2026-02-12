package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.task.TaskDto;
import com.rkt.app.dto.responseDto.task.TaskResponseDto;
import com.rkt.app.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/add-task")
    public ResponseEntity<?> addNewTask(@Valid  @RequestBody() List<TaskDto> taskDto) throws InterruptedException {
//        System.out.println(taskDto);
        taskService.addNewTask(taskDto);
        return ResponseEntity.ok("Task added");
    }

    @GetMapping("/get-user-task-by-date")
    public ResponseEntity<?> getUserTaskByDate(@RequestParam("date") String date) {
        return ResponseEntity.ok(taskService.getUserTaskByDate(date));
    }

    @GetMapping("/get-all-task-hour-count-of-user")
    public ResponseEntity<?> getAllUsersTaskCountByDate() {
        return ResponseEntity.ok(taskService.getUsersAllTaskCountByDate());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteTask(@RequestParam("taskId") long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.ok("task deleted successfully...");
    }

    @GetMapping("/all-task-of-month")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllTaskOfMonth(@RequestParam("year") int year, @RequestParam("month") int month) {
        return ResponseEntity.ok(taskService.getAllTaskOfMonth(year, month));
    }

    @GetMapping("/all-task-of-month-of-user")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllTaskOfMonthOfUser(@RequestParam("from") String from, @RequestParam("to") String to, @RequestParam( "code") long code) {
        LocalDate toDate  = LocalDate.parse(to);
        LocalDate fromDate = LocalDate.parse(from);

        return ResponseEntity.ok(taskService.getAllTaskOfMonthOfUser(fromDate, toDate,code));
    }

    @GetMapping("/download-xl-of-tasks-of-project")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> downloadXlOfTasksOfProject(@RequestParam("projectId") long projectId) {

        ByteArrayInputStream data = taskService.downloadXlOfTasksOfProject(projectId);

        InputStreamResource file = new InputStreamResource(data);
        String fileName = "tasks.xlsx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=" + fileName)
                .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(file);
    }

    @PutMapping("/update-task")
    public ResponseEntity<?> updateTask(@RequestBody() TaskResponseDto taskResponseDto) {
        taskService.updateTask(taskResponseDto);
        return ResponseEntity.ok("Task updated successfully...");
    }

    @GetMapping("/test")
    public ResponseEntity<?> testRem() {
        taskService.dailyRemainder();
        return ResponseEntity.ok("Testing Done...");
    }

    @GetMapping("/download-monthly-project-task")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> downloadMonthlyProjectTask(@RequestParam("month") int month ,@RequestParam("year") int year ) {
        ByteArrayInputStream data = taskService.downloadMonthlyProjectTask(month,year);

        InputStreamResource file = new InputStreamResource(data);
        String fileName = "monthlyTasks.xlsx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=" + fileName)
                .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(file);
    }

}
