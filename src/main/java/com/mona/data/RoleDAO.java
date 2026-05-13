package com.mona.data;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.mona.models.Role;
import com.mona.models.RoleMapper;

@Repository
public class RoleDAO implements RoleDAOInterface {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addRole(Role role) {
        String sql = "INSERT INTO roles (name) VALUES (?)";
        int rowsAffected = jdbcTemplate.update(sql, role.getName());
        return rowsAffected > 0;
    }

    @Override
    public boolean updateRole(int id, Role role) {
        String sql = "UPDATE roles SET name=? WHERE role_id=?";
        int rowsAffected = jdbcTemplate.update(sql, role.getName(), id);
        return rowsAffected > 0;
    }

    @Override
    public boolean deleteRole(long roleId) {
        String sql = "DELETE FROM roles WHERE role_id=?";
        int rowsAffected = jdbcTemplate.update(sql, roleId);
        return rowsAffected > 0;
    }

    @SuppressWarnings("deprecation")
	@Override
    public Role getRoleById(long roleId) {
        String sql = "SELECT * FROM roles WHERE role_id=?";
        return jdbcTemplate.queryForObject(sql, new Object[]{roleId}, new RoleMapper());
    }

    @Override
    public List<Role> getAllRoles() {
        String sql = "SELECT * FROM roles";
        return jdbcTemplate.query(sql, new RoleMapper());
    }
}
