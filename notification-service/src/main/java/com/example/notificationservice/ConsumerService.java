
package com.example.notificationservice;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Service
public class ConsumerService {

  private Set<String> processed = new HashSet<>();
  private Random random = new Random();

  @KafkaListener(topics = "order-events", groupId = "notification-group")
  public void consume(String message) {
    if(processed.contains(message)) {
      System.out.println("Duplicate skipped: " + message);
      return;
    }

    int attempts = 0;
    while(attempts < 3) {
      try {
        if(random.nextBoolean()) throw new RuntimeException("Simulated failure");
        System.out.println("Processed: " + message);
        processed.add(message);
        return;
      } catch(Exception e) {
        attempts++;
        System.out.println("Retry " + attempts);
      }
    }

    System.out.println("Sent to DLQ: " + message);
  }
}
