package com.eventticket.model;

public class User {
    private String userID;
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    private String dateOfBirth;
    private String address;
    private String profileImage;
    private String role;

    private Notification notification;

    public User() {
    }

    public User(String userID, String name, String email, String password, String phoneNumber, String dateOfBirth, String address, String profileImage, Notification notification) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.profileImage = profileImage;

        this.notification = notification;
    }

    public User(String userID, String name, String email, String password, String phoneNumber, String dateOfBirth, String address, String profileImage) {
        this(userID, name, email, password, phoneNumber, dateOfBirth, address, profileImage, null);
    }

    public void register() {
    }

    public void login() {
    }

    public void logout() {
    }

    public void viewProfile() {
    }

    public void editProfile() {
    }

    public void changePassword() {
    }

    public void deleteAccount() {
    }

    public void displayUser() {
        System.out.println("--- User Profile ---");
        System.out.println("User ID: " + userID);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);

        if (notification != null) {
            notification.displayNotification();
        }
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Notification getNotification() {
        return notification;
    }

    public void setNotification(Notification notification) {
        this.notification = notification;
    }
}
