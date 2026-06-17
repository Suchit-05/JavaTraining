package Collection;

public class Review {
    public int reviewID;
    public int productID;
    public String reviewText;

    public Review(int i, int j, String string) {
        this.reviewID = reviewID;
        this.productID = productID;
        this.reviewText = reviewText;
    }

    public int getReviewID() {
        return reviewID;
    }

    public void setReviewID(int reviewID) {
        this.reviewID = reviewID;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    @Override
    public String toString() {
        return "Review [reviewID=" + reviewID + ", productID=" + productID + ", reviewText=" + reviewText + "]";
    }

    public void addReview(Review review) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addReview'");
    }   


    
}
