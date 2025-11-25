package ru.joxaren.rabbitmq.controller;


import com.rabbitmq.client.RpcClient;
import org.apache.logging.log4j.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.joxaren.rabbitmq.sevice.MessageSender;

@RestController
public class MainController {

    @Autowired
    private MessageSender messageSender;

    @PostMapping("/send")
    public ResponseEntity<?> send(@RequestBody String text){
        if (text.isBlank()){
            return new ResponseEntity<>(HttpStatusCode.valueOf(400));
        }
        messageSender.send(text);
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }

}
