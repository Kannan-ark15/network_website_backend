package com.network.auth.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "user_groups")
public class UserGroups {

    @Id
    @Column(name = "user_email", nullable = false, unique = true)
    private String userEmail;

    @Column(name="user_name")
    private String userName;

    @Column(name = "group_name")
    private String groupName;

    @Column(name="password")
    private String password;

    @Column(name="roles")
    private String roles;

    public UserGroups(String userEmail, String groupName, String password, String roles,String username) {
        this.userEmail = userEmail;
        this.groupName = groupName;
        this.password = password;
        this.roles = roles;
        this.userName=username;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "UserGroups{" +
                "userEmail='" + userEmail + '\'' +
                ", userName='" + userName + '\'' +
                ", groupName='" + groupName + '\'' +
                ", password='" + password + '\'' +
                ", roles='" + roles + '\'' +
                '}';
    }
}
