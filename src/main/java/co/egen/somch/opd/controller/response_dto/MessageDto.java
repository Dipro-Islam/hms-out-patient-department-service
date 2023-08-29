package co.egen.somch.opd.controller.response_dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageDto {

  private String message;
  private String message_color;
  private String border_color;
  private String border_shape;
}
