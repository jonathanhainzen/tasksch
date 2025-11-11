package com.jhs.tasksch.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "🚀 API TaskSch está rodando com sucesso!";
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}
