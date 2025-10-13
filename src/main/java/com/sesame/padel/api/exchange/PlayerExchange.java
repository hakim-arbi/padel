package com.sesame.padel.api.exchange;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerExchange {
  private Long id;

  @NotBlank
  private String name;

  @Min(0)
  private int ranking;

  @Email
  private String email;
}
