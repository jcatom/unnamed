package com.jml1024.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping(value = "/hello")
    public String hello() {
        return "hello Evil";
    }

    @GetMapping(value = "/goodbye")
    public String goodbye() {
        return "goodbye Evil";
    }
}
