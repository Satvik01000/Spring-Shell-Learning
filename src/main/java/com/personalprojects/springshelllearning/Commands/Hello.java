package com.personalprojects.springshelllearning.Commands;

import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.EnableCommand;
import org.springframework.stereotype.Component;

@Component
public class Hello {

    @Command(name = "hello")
    public void hello(){
        System.out.println("Hello, World!");
    }
}
