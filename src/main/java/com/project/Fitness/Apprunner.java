package com.project.Fitness;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Apprunner implements CommandLineRunner{


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application is started");
    }
}
