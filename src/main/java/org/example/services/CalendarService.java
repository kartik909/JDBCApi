package org.example.services;

import org.example.entity.CalendarEntity;
import org.example.repository.CalendarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
public class CalendarService {

    @Autowired
    CalendarRepository calendarRepository;

    public List<CalendarEntity> getCalendar(String status){

        var response = calendarRepository.getCalendar(status);
        return response;
    }

    public boolean saveCalendar(String name, String status){

        return calendarRepository.saveCalendar(name, status);

    }

    public boolean updateCalendar(String name, String status){
        return calendarRepository.upateCalendar(name, status);
    }
}
