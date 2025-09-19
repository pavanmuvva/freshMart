package com.example.demo.service.Impl;

import com.example.demo.entity.UserProductDetailMapping;
import com.example.demo.entity.UserProductMapping;
import com.example.demo.repository.UserProductMappingRepository;
import com.example.demo.service.UserProductMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserProductMappingServiceImpl implements UserProductMappingService {

    @Autowired
    private UserProductMappingRepository userProductMappingRepository;

    @Override
    public String saveUserProductList(UserProductMapping userProductMapping) {
        //Long userProductMappingRepository.findByIdMax();
        List<UserProductDetailMapping> userProductDetailMappingList = new ArrayList<>();
        Long count = 1l;
        userProductMapping.getProductList().forEach(product -> {
            UserProductDetailMapping userProductDetailMapping = new UserProductDetailMapping();
            userProductDetailMapping.setId(userProductDetailMappingList.size() + 1L);
            userProductDetailMapping.setUser_id(userProductMapping.getUser_id());
            userProductDetailMapping.setProduct_id(product.getProduct_id());
            userProductDetailMapping.setQuantity(product.getQuantity());
            userProductDetailMappingList.add(userProductDetailMapping);

        });
         userProductMappingRepository.saveAll(userProductDetailMappingList);
         return "success";
    }
}
