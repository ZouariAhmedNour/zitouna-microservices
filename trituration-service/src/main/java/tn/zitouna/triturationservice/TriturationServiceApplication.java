package tn.zitouna.triturationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients // active les clients HTTP déclaratifs
public class TriturationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TriturationServiceApplication.class, args);
    }
}
