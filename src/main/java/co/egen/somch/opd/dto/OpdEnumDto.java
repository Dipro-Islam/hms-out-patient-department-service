package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class OpdEnumDto {
	
	@NotEmpty
	private String enumKey;
	private String enumValue;
	private String parentKey;

}
