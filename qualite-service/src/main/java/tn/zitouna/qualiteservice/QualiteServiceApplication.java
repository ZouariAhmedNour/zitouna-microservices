package tn.zitouna.qualiteservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class QualiteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(QualiteServiceApplication.class, args);
    }
}
