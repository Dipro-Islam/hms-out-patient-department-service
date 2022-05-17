package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupSearchDto implements Searchable {
    private String name;
    private String parentId;
    private Integer page;
    private Integer size = 10;
    private String sortKey;
    private String sortOrder;
}
