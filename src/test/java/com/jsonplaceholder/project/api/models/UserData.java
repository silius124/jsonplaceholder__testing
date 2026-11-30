package com.jsonplaceholder.project.api.models;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserData {
    private Integer id;
    private String name;
    private String username;
    private String email;
    private AddressData address;
    private String phone;
    private String website;
    private CompanyData company;
}

