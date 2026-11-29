package org.airtirbe.LearnerManagementSytemBELC23;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @Autowired
    private HelloWorldService _helloWorldService;

//    public HelloWorldController(HelloWorldService helloWorldService) {
//        this._helloWorldService = helloWorldService;
//    }

    // HTTP MEthod
    @GetMapping("/")
    public String helloWorld() {
        return _helloWorldService.printHelloWorld();
    }
}
