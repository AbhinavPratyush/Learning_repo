package learn.Kafka.producer;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import java.time.LocalDateTime;
@SpringBootApplication
public class ProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProducerApplication.class, args);
	}

	@Bean
	public NewTopic newTopic(){
		return TopicBuilder.name("test")
				.partitions(2)
				.replicas(1).build();
	}

	@Bean
	 public ApplicationRunner runner(KafkaTemplate<String,String>template){
		return run->{
			String msg="this message is deliverd at "+LocalDateTime.now();
			template.send("test",msg);
		};

	}

}
