package com.example.demo1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CatsController {
    @RequestMapping("/cats")
    public String cats(){
        return "cats.html";
    }

}
