package co.egen.somch.opd.registrationapi.dto;

import lombok.Data;

@Data
public class Room {
    private String id;
    private String name;
    private String description;
    private Integer capacity;
    private String size;
    private String floorName;
}
