package org.example.entity;


import org.example.services.CalendarService;
import org.springframework.lang.NonNull;

public class CalendarEntity {

    @NonNull
    private int Id;

    private String name;
    private String status;

    public CalendarEntity(){

    }

    public CalendarEntity(int id, String name, String status){
        this.Id = id;
        this.name = name;
        this.status = status;
    }

    public CalendarEntity(String name, String status){
        this.name = name;
        this.status = status;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
