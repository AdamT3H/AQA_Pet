package org.example.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NovaPostGetWareHouseResModel {
    @JsonProperty("Ref")
    private String ref;

    @JsonProperty("Description")
    private String description;

    @JsonProperty("Number")
    private String number;

    @JsonProperty("CityDescription")
    private String cityDescription;

    @JsonProperty("ShortAddress")
    private String shortAddress;
}