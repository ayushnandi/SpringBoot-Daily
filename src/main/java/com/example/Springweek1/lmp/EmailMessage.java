package com.example.Springweek1.lmp;

import com.example.Springweek1.Notificationmethod;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="notify.name",havingValue="email")
public class EmailMessage implements Notificationmethod {
    @Override
    public void send(String msg){
        System.out.println("Hey from.. Email and here is your msg : "+msg);
    }
}
