package learn.Kafka.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;

import java.io.IOException;

public class KafkaService {
    ObjectMapper objectMapper=new ObjectMapper();
    @KafkaListener(id = "listner_id",topics = "test")
    public void listen(byte[] byteArray) throws IOException {
        Order order= objectMapper.readValue(byteArray,Order.class);
        System.out.println(order.toString());
    }
}
