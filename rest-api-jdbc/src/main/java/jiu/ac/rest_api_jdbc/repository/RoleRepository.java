package jiu.ac.rest_api_jdbc.repository;

import jiu.ac.rest_api_jdbc.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RoleRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Role> findAll() {
        try {
            String sql = "SELECT * FROM role";
            return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Role.class));
        } catch (Exception e){
            System.out.println(e);
            System.out.println("error in fetching");
            return new ArrayList<>();
        }

    }

    public Role findById(int id) {
        String sql = "SELECT * FROM roles WHERE role_id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Role.class), id);
    }

    public int save(Role role) {
        String sql = "INSERT INTO `role`(`name_role`) VALUES (" + role + ")";
        return jdbcTemplate.update(sql, role.getNameRole());
    }

    public int update(Role role) {
        String sql = "UPDATE roles SET role_name = ? WHERE role_id = ?";
        return jdbcTemplate.update(sql, role.getNameRole(), role.getRoleId());
    }

    public int delete(int id) {
        String sql = "DELETE FROM roles WHERE role_id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
