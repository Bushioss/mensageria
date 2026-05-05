package br.com.arua.mensageria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // Esta anotação liga o bagulho
public class MensageriaApplication {

    public static void main(String[] args) {
        SpringApplication.run(MensageriaApplication.class, args);
    }

}