package org.example.controller;

import org.example.services.CalendarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/calendar")
public class CalendarController {

    private final CalendarService calendarService;

    public CalendarController(CalendarService calendarService) {
        this.calendarService = calendarService;
    }

    @GetMapping("/status")
    public ResponseEntity<?> calendar(){

        var response = calendarService.getCalendar("auto");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/save")
    public ResponseEntity<?> calendar(@RequestHeader String status, @RequestHeader String name){

        try {
            //calendarService.saveCalendar(name, status);
            calendarService.updateCalendar(name, status);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.ok("Saved !!!");
    }
}
