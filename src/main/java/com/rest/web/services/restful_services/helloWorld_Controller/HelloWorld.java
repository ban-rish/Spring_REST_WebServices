package com.rest.web.services.restful_services.helloWorld_Controller;

import java.util.Locale;
import org.jspecify.annotations.Nullable;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    private MessageSource messageSource;

    public HelloWorld(MessageSource ms) {
        this.messageSource = ms;
    }

    @GetMapping(path = "/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping(path = "/hello-world")
    public HelloWorldBean helloWorld() {
        return new HelloWorldBean("Hello World");
    }

    @GetMapping(path = "/hello/variable/{name}")
    public HelloWorldBean helloWorldPathVariable(@PathVariable String name) {
        return new HelloWorldBean(String.format("Hello World, %s", name));
    }

    @GetMapping(path = "/hello/internationalization")
    public String helloInternationalization() {

        @Nullable
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("good.morning.message", null, "default message", locale);
    }

}
