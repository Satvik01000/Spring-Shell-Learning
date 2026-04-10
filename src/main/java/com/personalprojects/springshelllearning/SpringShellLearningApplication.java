package com.personalprojects.springshelllearning;

import com.personalprojects.springshelllearning.Commands.Hello;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.shell.core.command.annotation.EnableCommand;

@SpringBootApplication
//@EnableCommand(Hello.class)
public class SpringShellLearningApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringShellLearningApplication.class, args);
    }

}
