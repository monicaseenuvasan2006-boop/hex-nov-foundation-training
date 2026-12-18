package com.dao.impl;

import com.dao.ProductDao;
import com.dto.Reviewdto;
import com.repository.ProductRepository;

import java.util.List;

public class ProductDaoImpl implements ProductDao {
    ProductRepository productRepository=new ProductRepository();
    @Override
    public List<Reviewdto> getProductInfo(int productId) {

        return productRepository.getProductInfo(productId);
    }
}
