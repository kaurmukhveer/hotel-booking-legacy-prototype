package com.mona.services;

import java.util.List;
import com.mona.data.RoleDAOInterface;
import com.mona.models.Role;

public class RoleService implements RoleServiceInterface {

    private RoleDAOInterface roleDAO;

    @Override
    public List<Role> getAllRoles() {
        return roleDAO.getAllRoles();
    }

    @Override
    public Role getRoleById(int id) {
        return roleDAO.getRoleById(id);
    }

    @Override
    public boolean addRole(Role role) {
        return roleDAO.addRole(role);
    }

    @Override
    public boolean updateRole(int id, Role updatedRole) {
        return roleDAO.updateRole(id, updatedRole);
    }

    @Override
    public boolean deleteRole(int id) {
        return roleDAO.deleteRole(id);
    }
}

