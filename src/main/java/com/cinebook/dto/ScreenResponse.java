
package com.cinebook.dto;

public class ScreenResponse {

    private Long id;
    private String name;
    private String screenType;
    private Integer seatingCapacity;
    private Long theatreId;
    private String theatreName;

    public ScreenResponse(
            Long id,
            String name,
            String screenType,
            Integer seatingCapacity,
            Long theatreId,
            String theatreName) {

        this.id = id;
        this.name = name;
        this.screenType = screenType;
        this.seatingCapacity = seatingCapacity;
        this.theatreId = theatreId;
        this.theatreName = theatreName;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getScreenType() {
        return screenType;
    }

    public Integer getSeatingCapacity() {
        return seatingCapacity;
    }

    public Long getTheatreId() {
        return theatreId;
    }

    public String getTheatreName() {
        return theatreName;
    }
}
