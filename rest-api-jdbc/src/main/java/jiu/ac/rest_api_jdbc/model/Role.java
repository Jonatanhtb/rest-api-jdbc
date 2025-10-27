package jiu.ac.rest_api_jdbc.model;

public class Role {

    private int roleId;
    private String nameRole;

    public Role() {}

    public Role(int roleId, String roleName) {
        this.roleId = roleId;
        this.nameRole = roleName;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getNameRole() {
        return nameRole;
    }

    public void setNameRole(String nameRole) {
        this.nameRole = nameRole;
    }

    @Override
    public String toString() {
        return "Role{" +
                "roleId=" + roleId +
                ", roleName='" + nameRole + '\'' +
                '}';
    }
}
