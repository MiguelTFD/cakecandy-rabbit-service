package com.cakecandy.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.cakecandy.entity.audit.EventLog;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@Service
public class MessageConsumerService {

  @RabbitListener(queues = "${app.queue.name}")
  public void receiveMessage(String message) {
    try {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      EventLog log = mapper.readValue(message, EventLog.class);
      System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
      System.out.println("Mensaje recibido desde RabbitMQ: ");
      System.out.println("Date: " + log.getEventLogDate());
      System.out.println("Id: " + log.getEventLogId());
      System.out.println("Message: " + log.getEventLogMessage());
      System.out.println("Structure: " + message);
      System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
    } catch (Exception e) {
      e.printStackTrace();
      System.err.println("Error on get the message: " + e.getMessage());
    }
  }
}
