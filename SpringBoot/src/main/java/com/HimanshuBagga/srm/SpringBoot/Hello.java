package com.HimanshuBagga.srm.SpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @GetMapping("/")
    public String hello(){
        return "Hello this is a SpringBoot Full applocation without any frontend";
    }
}
