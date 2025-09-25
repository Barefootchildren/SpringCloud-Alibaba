package com.coder.controller;

import com.coder.entity.AlarmMessage;
import com.coder.entity.Mail;
import com.coder.server.MailService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("alarm")
public class AlarmController {
    Logger logger=  org.slf4j.LoggerFactory.getLogger(AlarmController.class);
    @Value("${spring.mail.username}")
    private String from;
    @Resource
    private MailService mailService;
    @PostMapping("handle")
    public void handleAlarm(@RequestBody List<AlarmMessage> alarmMessages) {
        System.out.println("告警信息:"+alarmMessages);
        Mail mail = new Mail();
        mail.setFrom(from);
        mail.setTo("<EMAIL>");
        mail.setSubject("业务系统告警");
        StringBuilder stringBuilder = new StringBuilder();
        for (AlarmMessage alarmMessage : alarmMessages) {
            stringBuilder.append("告警信息：").append(alarmMessage.getAlarmMessage()).append("\n");
            mail.setContent(stringBuilder.toString());
            mailService.sendMail(mail);
            logger.info(stringBuilder.toString());
        }
    }
}
