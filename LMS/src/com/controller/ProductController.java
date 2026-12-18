package com.controller;

import com.dao.ProductDao;
import com.dao.impl.ProductDaoImpl;
import com.dto.Reviewdto;

import java.util.List;
import java.util.Scanner;

public class ProductController {
    ProductDao productDao=new ProductDaoImpl();
    public void fetchinfo(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the product id to get review");
        int productId=sc.nextInt();
        List<Reviewdto> list=productDao.getProductInfo(productId);
        if(list.isEmpty()){
            System.out.println("No reviews");
        }
        else{
            list.forEach(System.out::println);
        }
    }

}
