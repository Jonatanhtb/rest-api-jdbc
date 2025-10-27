package jiu.ac.rest_api_jdbc.repository;

import jiu.ac.rest_api_jdbc.model.Purchase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PurchaseRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Purchase> findAll() {
        try {
            String sql = "SELECT * FROM purchases";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Purchase.class));
        } catch (Exception e) {
            System.out.println(e);
            System.out.println("Error fetching purchases");
            return new ArrayList<>();
        }
    }

    public Purchase findById(int id) {
        String sql = "SELECT * FROM purchases WHERE purchase_id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Purchase.class), id);
    }

    public int save(Purchase purchase) {
        String sql = "INSERT INTO purchases (user_id, drug_id, quantity, total_price) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, purchase.getUserId(), purchase.getDrugId(), purchase.getQuantity(), purchase.getTotalPrice());
    }

    public int update(Purchase purchase) {
        String sql = "UPDATE purchases SET user_id = ?, drug_id = ?, quantity = ?, total_price = ? WHERE purchase_id = ?";
        return jdbcTemplate.update(sql, purchase.getUserId(), purchase.getDrugId(), purchase.getQuantity(), purchase.getTotalPrice(), purchase.getPurchaseId());
    }

    public int delete(int id) {
        String sql = "DELETE FROM purchases WHERE purchase_id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
