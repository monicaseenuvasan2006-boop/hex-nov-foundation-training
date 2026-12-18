package com.dao;

import com.dto.Reviewdto;

import java.util.List;

public interface ProductDao {
    List<Reviewdto> getProductInfo(int productId);
}
