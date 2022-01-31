package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {
    
    private String id;
    private String name;
    private String description;
    private Integer capacity;
    private String size;
    private String floorName;
}
