package com.rest.web.services.restful_services.helloWorld_Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {
    @GetMapping(path = "/hello")
    public String hello(){
        return "Hello World";
    }

    @GetMapping(path = "/hello-world")
    public HelloWorldBean helloWorld(){
        return new HelloWorldBean("Hello World");
    }

    @GetMapping(path = "/hello/variable/{name}")
    public HelloWorldBean helloWorldPathVariable(@PathVariable String name){
        return new HelloWorldBean(String.format("Hello World, %s", name));
    }

}
