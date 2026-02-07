package com.demo.FirstSpring;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name){
        return "Hello "+name;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World!";
    }
    @PostMapping("/hello")
    public String sayHelloPost(@RequestBody String name) {
        return "Hello" + name + "!";
    }
}
