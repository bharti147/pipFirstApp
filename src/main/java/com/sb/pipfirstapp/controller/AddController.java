package com.sb.pipfirstapp.controller;

import com.sb.pipfirstapp.service.interfaces.AddService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddController {
    @Autowired
    private AddService addService;

    @GetMapping("/add")
    public int add (int val1, int val2){


        int result = addService.add(val1, val2);
        return result;
    }

}
