package com.anas.SpringSecurity.StudentController;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class hello {


        @GetMapping("/hello")

        public String greet(HttpServletRequest request){
            return  "hello word" + request.getSession().getId();
        }
        @GetMapping("/about")

        public String about(HttpServletRequest request){
            return  "hello rd"+ request.getSession().getId();
        }
    }



