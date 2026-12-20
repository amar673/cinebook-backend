
package com.cinebook.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class TheatreRequest {

    @NotBlank(message = "Theatre name is required")
    @Size(max = 200)
    private String name;

    @NotBlank(message = "Theatre address is required")
    @Size(max = 500)
    private String address;

    @NotNull(message = "Total screens is required")
    @Positive(message = "Total screens must be positive")
    private Integer totalScreens;

    @NotBlank(message = "Facilities are required")
    private String facilities;

    @NotNull(message = "City ID is required")
    @Positive(message = "City ID must be positive")
    private Long cityId;

    public TheatreRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getTotalScreens() {
        return totalScreens;
    }

    public void setTotalScreens(Integer totalScreens) {
        this.totalScreens = totalScreens;
    }

    public String getFacilities() {
        return facilities;
    }

    public void setFacilities(String facilities) {
        this.facilities = facilities;
    }

    public Long getCityId() {
        return cityId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }
}
