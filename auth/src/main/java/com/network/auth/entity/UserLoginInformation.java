package com.network.auth.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_login_info")
public class UserLoginInformation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name="email", nullable = false)
    private String email;

    @Column(name="is_Enterpirse")
    private boolean isEnterprise;

    @Column(name = "location",nullable = false)
    private String location;

    @Column(name="city",nullable = false)
    private String City;

    @Column(name="country",nullable = false)
    private String country;

    @Column(name="pinCode",nullable = false)
    private String pinCode;

    @ManyToOne
    @JoinColumn(name = "user_group", referencedColumnName = "user_email", nullable = false)
    private UserGroups userGroup;

    public UserLoginInformation(Long id, String firstName, String lastName, String email, boolean isEnterprise, String location, String city, String country, String pinCode, UserGroups userGroup) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.isEnterprise = isEnterprise;
        this.location = location;
        this.City = city;
        this.country = country;
        this.pinCode = pinCode;
        this.userGroup = userGroup;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnterprise() {
        return isEnterprise;
    }

    public void setEnterprise(boolean enterprise) {
        isEnterprise = enterprise;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public UserGroups getUserGroup() {
        return userGroup;
    }

    public void setUserGroup(UserGroups userGroup) {
        this.userGroup = userGroup;
    }

    @Override
    public String toString() {
        return "UserLoginInformation{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", isEnterprise=" + isEnterprise +
                ", location='" + location + '\'' +
                ", City='" + City + '\'' +
                ", country='" + country + '\'' +
                ", pinCode='" + pinCode + '\'' +
                ", userGroup=" + userGroup +
                '}';
    }
}
