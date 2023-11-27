package co.egen.somch.opd.controller.response_dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
//queue display response for ESL
public class DoctorQueueDisplayResponseDto {

  private MessageDto message;
  private TokenDto token;
}



