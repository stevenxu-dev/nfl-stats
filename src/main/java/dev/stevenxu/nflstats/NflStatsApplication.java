package dev.stevenxu.nflstats;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@EnableSpringDataWebSupport(pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
@SpringBootApplication
public class NflStatsApplication {

    public static void main(String[] args) {
        SpringApplication.run(NflStatsApplication.class, args);
    }

}
