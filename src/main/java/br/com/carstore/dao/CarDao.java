package br.com.carstore.dao;

import br.com.carstore.model.CarDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;


@Repository
public class CarDao {

    private final JdbcTemplate jdbc;

    public CarDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<CarDTO> rowMapper = (rs, rowNum) -> {
        CarDTO dto = new CarDTO();
        dto.setId(rs.getString("id"));
        dto.setName(rs.getString("name"));
        dto.setColor(rs.getString("color"));
        return dto;
    };

    public List<CarDTO> findAll() {
        String sql = "SELECT id, name, color FROM car";
        return jdbc.query(sql, rowMapper);
    }

    public void save(CarDTO carDTO) {

        carDTO.setId(UUID.randomUUID().toString());
        String sql = "INSERT INTO car (id, name, color) VALUES (?, ?, ?)";
        jdbc.update(sql, UUID.randomUUID().toString(), carDTO.getName(), carDTO.getColor());
    }

    public void deleteById(String id) {
        String sql = "DELETE FROM car WHERE id = ?";
        jdbc.update(sql, id);
    }

    public void update(String id, CarDTO carDTO) {
        String sql = "UPDATE car SET name = ?, color = ? WHERE id = ?";
        jdbc.update(sql, carDTO.getName(), carDTO.getColor(), id);
    }
}

