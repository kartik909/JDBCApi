package org.example.repository;

import java.util.List;

import org.example.entity.CalendarEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;


@Component
public class CalendarRepository {

    private final JdbcTemplate jdbcTemplate;

    public CalendarRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CalendarEntity> getCalendar(String status){

        return jdbcTemplate.query("SELECT * from calendar", BeanPropertyRowMapper.newInstance(CalendarEntity.class));

    }

    public boolean saveCalendar(String name, String status){

        String sql = "INSERT INTO calendar (name, status) VALUES (?, ?)";

        try {
            var response = jdbcTemplate.update(sql, name, 1,3,4,5,5,"ksnsncksc",3,4,5,5);
        } catch (DataAccessException e) {
            throw new RuntimeException(e);
        }
        return true;
    }

    public boolean upateCalendar(String name, String status){

        String sql = "UPDATE calendar set name = ? where Id = 1";

        try {
            var response = jdbcTemplate.update(sql, name);
        } catch (DataAccessException e) {
            throw new RuntimeException(e);
        }
        return true;
    }
}
