package tn.esprit.marambouzadi4cce2;

import jdk.jfr.Enabled;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MaramBouzadiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MaramBouzadiApplication.class, args);
    }

}
