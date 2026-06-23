package ra.demo.bai2;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;
    public NotificationController(KafkaTemplate<String, NotificationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/promotion")
    public String sendPromotion(@RequestBody NotificationEvent event) {
        kafkaTemplate.send( "promotion-topic", event.getUserId(), event);
        return "Notification queued successfully";
    }
}

@Component
public class EmailConsumer {
    @KafkaListener(topics = "promotion-topic", groupId = "email-group")
    public void consume(NotificationEvent event) {
        System.out.println("Sending email to user: " + event.getUserId()); // Call Email Provider
    }
}

@Component public class SmsConsumer {
    @KafkaListener( topics = "promotion-topic", groupId = "sms-group")
    public void consume(NotificationEvent event) {
        System.out.println( "Sending SMS to user: " + event.getUserId()); // Call SMS Provider } }
    }
}