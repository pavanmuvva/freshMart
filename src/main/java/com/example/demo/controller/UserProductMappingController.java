package com.example.demo.controller;

import com.example.demo.entity.UserProductMapping;
import com.example.demo.service.Impl.UserProductMappingServiceImpl;
import com.example.demo.service.UserProductMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user/product")
public class UserProductMappingController {

    @Autowired
    private UserProductMappingService userProductMappingService;

    @PostMapping
    public String saveUserProductList(@RequestBody UserProductMapping userProductMapping) {
        return userProductMappingService.saveUserProductList(userProductMapping);
    }
}
