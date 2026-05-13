package com.mona.data;



import java.util.List;
import com.mona.models.Role;

public interface RoleDAOInterface {
    boolean addRole(Role role);
    boolean updateRole(int id,Role role);
    boolean deleteRole(long roleId);
    Role getRoleById(long roleId);
    List<Role> getAllRoles();
}

