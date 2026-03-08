package com.renext.dto;

import jakarta.validation.constraints.*;

public class UpdateUserRequest {

    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    @Size(max = 20, message = "Contact number must not exceed 20 characters")
    @Pattern(regexp = "^[+]?[0-9]{7,20}$", message = "Invalid contact number format")
    private String contactNumber;

    private String address;

    @Email(message = "Invalid email format")
    @Size(max = 255, message = "Email must not exceed 255 characters")
    private String email;

    // Note: username is intentionally excluded — username is not editable after creation

    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    public UpdateUserRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
