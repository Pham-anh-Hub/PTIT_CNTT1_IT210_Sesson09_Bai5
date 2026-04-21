package org.example.ptit_cntt1_it210_session09_bai5.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("")
public class HomeController {

    @GetMapping({"/", "/home"})
    public String getHome(){
        return "home";
    }
}
