package com.mona.services;



import java.util.List;
import com.mona.models.Role;

public interface RoleServiceInterface {

    List<Role> getAllRoles();

    Role getRoleById(int id);

    boolean addRole(Role role);

    boolean updateRole(int id, Role updatedRole);

    boolean deleteRole(int id);
}

