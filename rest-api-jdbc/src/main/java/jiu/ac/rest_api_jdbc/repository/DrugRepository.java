package jiu.ac.rest_api_jdbc.repository;

import jiu.ac.rest_api_jdbc.model.Drug;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DrugRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Drug> findAll() {
        try {
            String sql = "SELECT * FROM drugs";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Drug.class));
        } catch (Exception e) {
            System.out.println(e);
            System.out.println("Error fetching drugs");
            return new ArrayList<>();
        }
    }

    public Drug findById(int id) {
        String sql = "SELECT * FROM drugs WHERE drug_id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Drug.class), id);
    }

    public int save(Drug drug) {
        String sql = "INSERT INTO drugs (drug_name, price, stock) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, drug.getDrugName(), drug.getPrice(), drug.getStock());
    }

    public int update(Drug drug) {
        String sql = "UPDATE drugs SET drug_name = ?, price = ?, stock = ? WHERE drug_id = ?";
        return jdbcTemplate.update(sql, drug.getDrugName(), drug.getPrice(), drug.getStock(), drug.getDrugId());
    }

    public int delete(int id) {
        String sql = "DELETE FROM drugs WHERE drug_id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
