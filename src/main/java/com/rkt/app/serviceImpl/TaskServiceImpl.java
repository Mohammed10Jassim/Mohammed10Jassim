package com.rkt.app.serviceImpl;

import com.rkt.app.convertor.TaskExcelConvertor;
import com.rkt.app.dto.requestDto.task.TaskDto;
import com.rkt.app.dto.requestDto.task.UserTaskListDto;
import com.rkt.app.dto.responseDto.task.TaskCountAndTimeSpendForDateDto;
import com.rkt.app.dto.responseDto.task.TaskResponseDto;
import com.rkt.app.entity.MailTemplateEntity;
import com.rkt.app.entity.ProjectEntity;
import com.rkt.app.entity.TaskEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.ProjectNotPresentException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.mail.MailService;
import com.rkt.app.repository.MailTemplateRepository;
import com.rkt.app.repository.ProjectRepository;
import com.rkt.app.repository.TaskRepository;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.TaskService;
import jakarta.annotation.PostConstruct;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private MailService mailService;


    @Override
    public void addNewTask(List<TaskDto> listOfTaskDto) {
       if (listOfTaskDto.isEmpty()){
           throw new GeneralException("Add atleast one task");
       }
        for(TaskDto taskDto:listOfTaskDto) {
            if (taskDto.getTaskDescription().length() > 0 && taskDto.getTaskTitle().length() > 0 && taskDto.getTaskDate().length() > 0
                    && taskDto.getMinutes() != 0 && taskDto.getTaskDate().length() > 0) {
                long projectId = Long.parseLong(taskDto.getProjectId());

                if (projectId == 0) {
                    addNewTaskWithOutProject(taskDto);
                    continue;
                }

                ProjectEntity projectEntity = projectRepository.findById(projectId).orElseThrow(
                        () -> new ProjectNotPresentException(
                                String.format("Project with app id : %s not present.", projectId)
                        )
                );

                UserEntity userEntity = getUserFromSecurityContext();


                TaskEntity taskEntity = TaskEntity.builder()
                        .taskTitle(taskDto.getTaskTitle())
                        .taskDescription(taskDto.getTaskDescription())
                        .taskDate(LocalDate.parse(taskDto.getTaskDate()))
                        .minutes(taskDto.getMinutes())
                        .billable(taskDto.isBillable())
                        .projectEntity(projectEntity)
                        .assignedUser(userEntity)
                        .build();

                //=================Mapping task to project=====================

                Set<TaskEntity> setOfTasks = projectEntity.getTaskEntitySet();

                setOfTasks.add(taskEntity);

                projectEntity.setTaskEntitySet(setOfTasks);

                taskEntity = taskRepository.save(taskEntity);

                //================== Mapping task to user=========================
                Set<TaskEntity> assignedTaskToUser = userEntity.getSetOfTask();
                assignedTaskToUser.add(taskEntity);
                userEntity.setSetOfTask(assignedTaskToUser);
                userRepository.save(userEntity);
                //===============================================================

                projectRepository.save(projectEntity);
            } else {
                throw new GeneralException("All fields are mandatory");
            }
        }
    }

    @Override
    public void updateTask(TaskResponseDto taskResponseDto) {
        TaskEntity taskEntity = taskRepository.findById(taskResponseDto.getTaskId())
                .orElseThrow(
                        () -> new GeneralException("task does not exist with given task Id")
                );

        ProjectEntity projectEntity = projectRepository.findById(taskResponseDto.getProjectId()).orElseGet(() ->null);

        taskEntity.setTaskDescription(taskResponseDto.getTaskDescription());
        taskEntity.setTaskTitle(taskResponseDto.getTaskTitle());
        taskEntity.setBillable(taskResponseDto.getBillable().equalsIgnoreCase("yes"));
        taskEntity.setMinutes(taskResponseDto.getMinutesSpend());
        taskEntity.setProjectEntity(projectEntity);

        taskRepository.save(taskEntity);
    }

    @Override
    public List<TaskResponseDto> getUserTaskByDate(String date) {

        LocalDate localDate = null;
        try {
            localDate = LocalDate.parse(date);
        }
        catch (DateTimeParseException exception) {
            throw new GeneralException("please provide a valid date ");
        }
        UserEntity userEntity = getUserFromSecurityContext();

        List<TaskEntity> listOfTask = taskRepository.findByAssignedUser_IdAndTaskDate(userEntity.getId(), localDate);

        return listOfTask.stream()
                .map(
                        (taskEntity) -> {

                            var projectEntity = taskEntity.getProjectEntity();

                            return TaskResponseDto.builder()
                                    .taskId(taskEntity.getId())
                                    .taskTitle(taskEntity.getTaskTitle())
                                    .taskDescription(taskEntity.getTaskDescription())
                                    .billable(taskEntity.isBillable() ? "Yes" : "No")
                                    .minutesSpend(taskEntity.getMinutes())
                                    .projectId((projectEntity!=null) ? projectEntity.getId() : 0)
                                    .projectName((projectEntity!= null) ? projectEntity.getProjectName() : "No Project")
                                    .build();
                        }
                )
                .collect(Collectors.toList());
    }

    @Override
    public void deleteTask(long taskId) {

        var userEntity = getUserFromSecurityContext();

        TaskEntity task = taskRepository.findById(taskId).orElseThrow(
                ()-> new UserNotPresentException("task does not exist")
        );


//        taskRepository.deleteById(taskId);


        if (task.getAssignedUser().getId() == userEntity.getId()) {

            var projectEntity = task.getProjectEntity();

            if(projectEntity != null) {
                projectEntity.getTaskEntitySet().remove(task);
                projectRepository.save(projectEntity);
            }

            userEntity.getSetOfTask().remove(task);
            userRepository.save(userEntity);
            taskRepository.deleteById(taskId);
            return;
        }

        throw new ProjectNotPresentException("you cannot delete this task ");

    }

    @Override
    public List<TaskCountAndTimeSpendForDateDto> getUsersAllTaskCountByDate() {
        UserEntity userEntity = getUserFromSecurityContext();

        Set<TaskEntity> taskEntitySet = userEntity.getSetOfTask();
        Map<LocalDate,List<Integer>> localDateListHashMap = new HashMap<>();

        taskEntitySet.forEach(
                (taskEntity )-> {
                    List<Integer> list = localDateListHashMap.get(taskEntity.getTaskDate());

                    if(list == null ) {
                        list = new ArrayList<>(List.of(0, 0));
                    }

                    int timeSpend = list.get(0) + taskEntity.getMinutes();
                    int taskCount = list.get(1) + 1;

                    list.add(0, timeSpend);
                    list.add(1,taskCount);
                    localDateListHashMap.put(taskEntity.getTaskDate(),list);
                }
        );



        return localDateListHashMap.keySet().stream()
                .map(
                        (localDate) -> {
                            var listOfCountAndTime = localDateListHashMap.get(localDate);

                            return TaskCountAndTimeSpendForDateDto.builder()
                                    .date(localDate.toString())
                                    .timeSpend(listOfCountAndTime.get(0))
                                    .taskCount(listOfCountAndTime.get(1))
                                    .build();
                        }
                )
                .collect(Collectors.toList());
    }

    @Override
    public ByteArrayInputStream downloadXlOfTasksOfProject(long projectId) {
        List<Object[]> allTasksOfProject = taskRepository.getAllTasksOfProject(projectId);

        if(allTasksOfProject.isEmpty()) {
            throw new GeneralException("NOTHING TO DOWNLOAD");
        }
        String projectName = projectRepository.getProjectNameByProjectId(projectId);

        // *** CONVERT THE DATA TO EXCEL SHEET *****
        // and store it in a byteArrayInputStream....
        return TaskExcelConvertor.dataToExcel(projectName, allTasksOfProject);
    }

//    @Override
//    public Object getAllTaskOfMonth(int year, int month) {
//        Map<String, Map<Integer, Map<String, BigDecimal>>> result = new HashMap<>();
//            var listOfObj = taskRepository.getAllTaskOfMonth(month, year);
//
//            listOfObj.forEach(objectArray -> {
//                var name = (String) objectArray[0];
//                var empid = (long)objectArray[1];
//                var department = (String)objectArray[5];
//                var manager = (String)objectArray[6];
//                var totalTime = (BigDecimal) objectArray[2];
//                var billable = (boolean) objectArray[3];
//                var taskDate = (int) objectArray[4];
//                var dateMap = result.getOrDefault(name, new HashMap<>());
//                var billMap = dateMap.getOrDefault(taskDate, new HashMap<>());
//
//                billMap.put(billable ? "billable" : "nonBillable", totalTime);
//                dateMap.put(taskDate, billMap);
//                result.put(name, dateMap);
//            });
//            return result;
//    }

//    getAllUserDetailsWithTaskOfMonth

    @Override
    public Object getAllTaskOfMonth(int year, int month) {
        Map<Long, Map<Object, Map<Object, Object>>> result = new HashMap<>();
        var listOfObj = taskRepository.getAllTaskOfMonth(month, year);

        listOfObj.forEach(objectArray -> {
//            System.out.println("size of obj arr => "+objectArray.length);
            var name = (String) objectArray[0];
            var empId = (long)objectArray[1];
            var department = (String)objectArray[5];
            var manager = (String)objectArray[6];
            var totalTime = (BigDecimal) objectArray[2];
            var billable = (boolean) objectArray[3];
            var taskDate = (int) objectArray[4];
            var dateMap = result.getOrDefault(empId, new HashMap<>());
            if(!dateMap.containsKey("userDetails")) {
                dateMap.put("userDetails",Map.of("name",name,"manager",manager, "department",department));
            }
            var billMap = dateMap.getOrDefault(taskDate, new HashMap<>());

            billMap.put(billable ? "billable" : "nonBillable", totalTime);
            dateMap.put(taskDate, billMap);
            result.put(empId, dateMap);

        });
        return result;
    }

    @Override
    public Object getAllTaskOfMonthOfUser(LocalDate from, LocalDate to, long code) {
        List<UserTaskListDto> collect ;
            List<Object[]> userTaskList = taskRepository.getAllTaskOfUserInRange(from,to,code);
            if (from.isAfter(to)){
                throw new GeneralException("From Date can not be greater than To Date");
            }
            collect = userTaskList.stream()
                    .map(
                            obj -> UserTaskListDto.builder()
                                    .projectName((String) obj[0])
                                    .taskDate((Date) obj[1])
                                    .taskTitle((String) obj[2])
                                    .taskDescription((String) obj[3])
                                    .minutes((Integer) obj[4])
                                    .billable((Boolean) obj[5])
                                    .build()
                    )
                    .collect(Collectors.toList());
        return collect;
    }

    private void addNewTaskWithOutProject(TaskDto taskDto) {
        UserEntity userEntity = getUserFromSecurityContext();


        TaskEntity taskEntity = TaskEntity.builder()
                .taskTitle(taskDto.getTaskTitle())
                .taskDescription(taskDto.getTaskDescription())
                .taskDate(LocalDate.parse(taskDto.getTaskDate()))
                .minutes(taskDto.getMinutes())
                .billable(false)
                .projectEntity(null)
                .assignedUser(userEntity)
                .build();

        taskEntity = taskRepository.save(taskEntity);

        //================== Mapping task to user=========================
        Set<TaskEntity> assignedTaskToUser = userEntity.getSetOfTask();
        assignedTaskToUser.add(taskEntity);
        userEntity.setSetOfTask(assignedTaskToUser);
        userRepository.save(userEntity);
    }

    private UserEntity getUserFromSecurityContext() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        long userId = customUserDetails.getUserId();

        return userRepository.findById(userId)
                .orElseThrow(
                        () -> new UserNotPresentException(String.format("User with user Id : %s not present", userId))
                );
    }

    @Override
    public void dailyRemainder() {
        System.out.println("Daily Scheduler run at 5.30 pm????????????????????????????????????????????????????????????????????????????????");
        String[] userMailArray = taskRepository.getRemainingUserMail();
        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(1000)
                .orElseThrow(()-> new GeneralException("Mail Template not found"));

        if (!mailTemplateEntity.isScheduler()) {
            return;
        }

        for(String mail : userMailArray) {
            String rawBody = mailTemplateEntity.getContent();

            String from = mailTemplateEntity.getFromEmail();
            String subject = mailTemplateEntity.getSubject();
            String text = String.format(rawBody,
                    "MANAGEMENT",
                    "Rishikirti Technologies Pvt. Ltd.");
            String to = mail;

            mailService.sendmail(from,subject,text,to);
        }
    }

    @Override
    public void weeklyTimesheetRemainder() {
        System.out.println("Weekly Scheduler run at 9 am monday ?????????????????????????????????????????????????????????????????????????????????????");
        String[] userMailArray = taskRepository.getUserMailWorkedLessThan45HourWeekly();
        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(1001)
                .orElseThrow(()-> new GeneralException("Mail Template not found"));

        if (!mailTemplateEntity.isScheduler()) {
            return;
        }

        for(String mail : userMailArray) {
            String rawBody = mailTemplateEntity.getContent();

            String from = mailTemplateEntity.getFromEmail();
            String subject = mailTemplateEntity.getSubject();
            String text = String.format(rawBody,
                    "MANAGEMENT",
                    "Rishikirti Technologies Pvt. Ltd.");
            String to = mail;

            mailService.sendmail(from,subject,text,to);
        }

    }

    @Override
    public ByteArrayInputStream downloadMonthlyProjectTask(int month , int year) {
        List<Object[]> allMonthlyProjectTask = taskRepository.getAllMonthlyProjectTask(month,year);

        if(allMonthlyProjectTask.isEmpty()) {
            throw new GeneralException("NOTHING TO DOWNLOAD");
        }
        // *** CONVERT THE DATA TO EXCEL SHEET *****
        // and store it in a byteArrayInputStream....
        return TaskExcelConvertor.dataToExcel(allMonthlyProjectTask);
    }
}
