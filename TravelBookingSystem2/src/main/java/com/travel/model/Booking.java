package com.travel.model;

public class Booking {
    private int booking_id;
    private String customer_name;
    private String destination;
    private double ticket_price;
    private String travel_date;
    private String status;

    public Booking(int booking_id, String customer_name, String destination, double ticket_price, String travel_date,String status) {
        this.booking_id = booking_id;
        this.customer_name = customer_name;
        this.destination = destination;
        this.ticket_price = ticket_price;
        this.travel_date = travel_date;
        this.status = status;
    }

    // Getters
    public int getBooking_id() { return booking_id; }
    public String getCustomer_name() { return customer_name; }
    public String getDestination() { return destination; }
    public double getTicket_price() { return ticket_price; }
    public String getTravel_date() { return travel_date; }
    public String getStatus() { return status; }
}