package com.model;

public class Review {
    //review(id int, rating int, review_text varchar(255), product_id int)*/
    private int id;
   private  int rating;
    private String reviewText;
    private int productId;

    public Review(int id,int rating,String reviewText,int productId) {
        this.id = id;
        this.rating=rating;
        this.reviewText=reviewText;
        this.productId=productId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating=" + rating +
                ", reviewText='" + reviewText + '\'' +
                ", productId=" + productId +
                '}';
    }
}
