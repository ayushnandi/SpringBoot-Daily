package com.example.Springweek1.lmp;

import com.example.Springweek1.Notificationmethod;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component
@Qualifier("sms")
public class SMSMessage implements Notificationmethod {
    @Override
    public void send(String msg){
        System.out.println("Hey from.. sms and here is your msg : "+msg);
    }
}
