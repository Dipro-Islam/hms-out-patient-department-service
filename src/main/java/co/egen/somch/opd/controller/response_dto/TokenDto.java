package co.egen.somch.opd.controller.response_dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
//queue display token for ESL
public class TokenDto {
  private String token_part_1;
  private String part_1_color;
  private String part_1_border_color;
  private String part_1_border_shape;
  private String token_part_2;
  private String part_2_color;
  private String part_2_border_color;
  private String part_2_border_shape;
  private Boolean recalled_current_serial_no;
}
