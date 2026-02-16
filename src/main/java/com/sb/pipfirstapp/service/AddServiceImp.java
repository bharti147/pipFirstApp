package com.sb.pipfirstapp.service;

import com.sb.pipfirstapp.service.interfaces.AddService;
import org.springframework.stereotype.Service;

@Service
public class AddServiceImp implements AddService {
@Override
    public int add(int val1, int val2){
       int result = val1 + val2;
        return result;
    }
}
