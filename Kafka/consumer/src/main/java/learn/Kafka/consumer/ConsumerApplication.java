package learn.Kafka.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;

import java.io.IOException;

@SpringBootApplication
public class ConsumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsumerApplication.class, args);
	}
//
//	@Bean
//	public NewTopic topic(){
//		return TopicBuilder.name("test").partitions(2)
//				.replicas(1).build();
//
//	}



//	@Autowired
	ObjectMapper objectMapper=new ObjectMapper();
	@KafkaListener(id = "listner_id",topics = "test")
	public void listen(byte[] byteArray) throws IOException {
		Order order= objectMapper.readValue(byteArray,Order.class);
//		System.out.println(order.toString());
	}

}
