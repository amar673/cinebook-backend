
package com.cinebook.dto;

public class TheatreResponse {

    private Long id;
    private String name;
    private String address;
    private Integer totalScreens;
    private String facilities;
    private Long cityId;
    private String cityName;

    public TheatreResponse(
            Long id,
            String name,
            String address,
            Integer totalScreens,
            String facilities,
            Long cityId,
            String cityName) {

        this.id = id;
        this.name = name;
        this.address = address;
        this.totalScreens = totalScreens;
        this.facilities = facilities;
        this.cityId = cityId;
        this.cityName = cityName;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Integer getTotalScreens() {
        return totalScreens;
    }

    public String getFacilities() {
        return facilities;
    }

    public Long getCityId() {
        return cityId;
    }

    public String getCityName() {
        return cityName;
    }
}
