package com.rkt.app.service;

import com.rkt.app.dto.requestDto.task.TaskDto;
import com.rkt.app.dto.responseDto.task.TaskResponseDto;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface TaskService {
    void addNewTask(List<TaskDto> taskDto);

    void updateTask(TaskResponseDto taskResponseDto);

    List<?> getUserTaskByDate(String date);

    void deleteTask(long taskId);

    List<?> getUsersAllTaskCountByDate();

    ByteArrayInputStream downloadXlOfTasksOfProject(long projectId);

    Object getAllTaskOfMonth(int year, int month);

    Object getAllTaskOfMonthOfUser(LocalDate from, LocalDate to, long code);

    void dailyRemainder();

    ByteArrayInputStream downloadMonthlyProjectTask(int month , int year);

    void weeklyTimesheetRemainder();
}
