package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.OpdLookup;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.Column;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookupDto {
    private String id;
    private String name;
    private String description;
    private OpdLookupDto parentOpdLookup;
    private String parentOpdLookupId;
}
