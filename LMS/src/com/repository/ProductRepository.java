package com.repository;

import com.dto.EnrolledCourseDto;
import com.dto.Reviewdto;
import com.model.Review;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;


public class ProductRepository {
    //fetch review info  by product id to return the review
    public static List<Reviewdto> getProductInfo(int product_id) {
        List<Reviewdto> list = new ArrayList<>();
        String sql = """

                select id,rating,review_text,product_id from review where product_id=?
""";
    try(
    Connection con= DBConnection.dbConnect() ){
        PreparedStatement stmt =con.prepareStatement(sql);
        stmt.setInt(1 ,product_id);
        ResultSet rst =stmt.executeQuery();
        while (rst.next()) {

            Reviewdto dto = new Reviewdto(
                    rst.getInt("id"),
                    rst.getInt("rating"),
                    rst.getString("review_text"),
                    rst.getInt("product_id")
            );

            list.add(dto);
        }

    }catch (SQLException e){
        e.printStackTrace();

    }
    return list;
    }

}
