package com.demography.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserResult {

    private String nat;
    private UserDob dob;
    private UserRegistered registered;

    public String getNat() {
        return nat;
    }

    public void setNat(String nat) {
        this.nat = nat;
    }

    public UserDob getDob() {
        return dob;
    }

    public void setDob(UserDob dob) {
        this.dob = dob;
    }

    public UserRegistered getRegistered() {
        return registered;
    }

    public void setRegistered(UserRegistered registered) {
        this.registered = registered;
    }
}

