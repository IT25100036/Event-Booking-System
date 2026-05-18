package com.eventticket.model;

public class Review {
    protected String reviewID;
    protected String userEmail;
    protected String userName;
    protected String eventID;
    protected String eventName;
    protected int rating;
    protected String comment;
    protected String reviewDate;
    protected String reviewType;

    public Review() {
    }

    public Review(String reviewID, int rating, String comment, String reviewDate) {
        this.reviewID = reviewID;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
    }

    public void submitReview() {
    }

    public void editReview() {
    }

    public void deleteReview() {
    }

    public void viewReview() {
    }

    public void displayReview() {
        System.out.println("--- Review Details ---");
        System.out.println("Review ID: " + reviewID);
        System.out.println("Rating: " + rating + "/5");
        System.out.println("Comment: " + comment);
    }

    public String getReviewID() {
        return reviewID;
    }

    public void setReviewID(String reviewID) {
        this.reviewID = reviewID;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEventID() {
        return eventID;
    }

    public void setEventID(String eventID) {
        this.eventID = eventID;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(String reviewDate) {
        this.reviewDate = reviewDate;
    }

    public String getReviewType() {
        return reviewType;
    }

    public void setReviewType(String reviewType) {
        this.reviewType = reviewType;
    }
}
