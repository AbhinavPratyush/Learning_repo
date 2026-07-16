package learn.Kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutionException;

@Service
public class KafkaService {

    @Autowired
    KafkaTemplate<String ,Order> temp;

public void hitIt() throws ExecutionException, InterruptedException {

    long start=System.currentTimeMillis();

    for(long i=0;i<1_000_000;i++){
    Order order=new Order(i," "+java.time.LocalDateTime.now());
    temp.send("test",order);

    }
    temp.flush();
    System.out.println(System.currentTimeMillis()-start);

}

}
