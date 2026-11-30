package com.jsonplaceholder.project.api.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressData {
    private String street;
    private String suite;
    private String city;
    private String zipcode;
    private GeoData geo;
}
