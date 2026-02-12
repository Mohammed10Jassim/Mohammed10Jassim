package com.rkt.app.convertor;

import com.rkt.app.mail.FeedbackFormUtil;
import com.rkt.app.service.TaskService;
import com.rkt.app.service.TicketService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class Schedular {

    @Autowired
    private TaskService taskService;

    @Autowired
    private FeedbackFormUtil feedbackFormUtil;

    @Autowired
    private TicketService ticketService;

    @Scheduled(cron = "0 30 17 ? * MON-SAT")
    public void dailyRemainder(){
        taskService.dailyRemainder();
    }

    @Scheduled(cron = "0 0 9 ? * MON")
    public void weeklyTimesheetRemainder(){
        taskService.weeklyTimesheetRemainder();
    }

//    @PostConstruct
    @Scheduled(cron = "0 0 9 28 * ?")
    public void monthlyFeedbackFormRemainder(){
        feedbackFormUtil.monthlyFeedbackFormAlertToUser();
    }

//    @PostConstruct
    @Scheduled(cron = "0 0 2 * * ?")
    public void rejectOldTicket(){
        ticketService.rejectOldTicket();
        log.info("Old ticket deleted successfully!!");
    }
}
