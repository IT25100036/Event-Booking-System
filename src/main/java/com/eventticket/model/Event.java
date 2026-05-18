package com.eventticket.model;

import java.util.List;
import java.util.ArrayList;

public class Event {
    public static class Session {
        private String date;
        private String time;
        public Session() {}
        public Session(String date, String time) { this.date = date; this.time = time; }
        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
        public String getTime() { return time; }
        public void setTime(String time) { this.time = time; }
    }

    private String eventID;
    private String title;
    private String category;
    private String date;
    private String time;
    private String location;
    private double price;
    private int totalSeats;
    private int availableSeats;
    private String image;
    private String description;
    
    private Seat seat;

    private Review review;

    private List<Session> sessions;

    public Event() {
        this.seat = new Seat("S-001", "0", "N/A", "N/A", "A01", "Regular", 0.0, true);
    }
    
    public Event(String eventID, String title, String category, String date, String time, String location, double price, int totalSeats, int availableSeats, String image, String description, Review review) {
        this.eventID = eventID;
        this.title = title;
        this.category = category;
        this.date = date;
        this.time = time;
        this.location = location;
        this.price = price;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.image = image;
        this.description = description;

        this.review = review;
        
        
        this.seat = new Seat(eventID + "_S1", eventID, "N/A", "N/A", "A1", "Standard", price, true);

        this.sessions = new ArrayList<>();
        if (date != null && time != null) {
            String[] dateArr = date.split(",");
            String[] timeArr = time.split(",");
            int len = Math.min(dateArr.length, timeArr.length);
            for (int i = 0; i < len; i++) {
                this.sessions.add(new Session(dateArr[i].trim(), timeArr[i].trim()));
            }
        }
    }


    public Event(String eventID, String title, String category, String date, String time, String location, double price, int totalSeats, int availableSeats, String image, String description) {
        this(eventID, title, category, date, time, location, price, totalSeats, availableSeats, image, description, null);
    }

    public void displayEvent() {
        System.out.println("--- Event Information ---");
        System.out.println("Event ID: " + eventID);
        System.out.println("Title: " + title);
        System.out.println("Location: " + location);
        System.out.println("Base Price: $" + price);
    
        seat.displaySeat();

    
        if (review != null) {
            review.displayReview();
        }
    }

    public void viewEvent() {}
    public void viewAvailableSessions() {}
    public void updateAvailableSeats() {}


    public String getEventID() {
         return eventID;
         }
          public void setEventID(String eventID) {
             this.eventID = eventID; 
            }
    public String getTitle() {
         return title;
         } 
         public void setTitle(String title) {
             this.title = title; 
            }
    public String getCategory() { 
        return category;
     }
      public void setCategory(String category) { 
        this.category = category; 
    }
    public String getDate() { 
        return date; 
    } 
    public void setDate(String date) { 
        this.date = date;
     }
    public String getTime() { 
        return time;
     }
      public void setTime(String time) { 
        this.time = time; 
    }
    public String getLocation() { 
        return location; 
    } 
    public void setLocation(String location) {
         this.location = location; 
        }
    public double getPrice() {
         return price; 
        }
         public void setPrice(double price) { 
            this.price = price;
         }
    public int getTotalSeats() { 
        return totalSeats; 
    } 
    public void setTotalSeats(int totalSeats) {
         this.totalSeats = totalSeats;
         }
    public int getAvailableSeats() { 
        return availableSeats;
     } 
     public void setAvailableSeats(int availableSeats) { 
        this.availableSeats = availableSeats;
     }
    public String getImage() {
         return image;
         }
          public void setImage(String image) {
             this.image = image;
             }
    public String getDescription() {
         return description; 
        } 
        public void setDescription(String description) { 
            this.description = description;
         }
    public Seat getSeat() {
         return seat; 
        } 
        public void setSeat(Seat seat) {
             this.seat = seat;
             }
    public Review getReview() {
         return review; 
        } 
        public void setReview(Review review) { 
            this.review = review; 
        }
    public List<Session> getSessions() {
         return sessions;
         }
          public void setSessions(List<Session> sessions) { 
            this.sessions = sessions; 
        }
}
