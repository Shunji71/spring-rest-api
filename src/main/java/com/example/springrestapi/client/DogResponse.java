package com.example.springrestapi.client;

public class DogResponse {
    private String message; // 画像URL
    private String status;  // "success"

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
