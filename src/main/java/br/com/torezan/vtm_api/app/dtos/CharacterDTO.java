package br.com.torezan.vtm_api.app.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CharacterDTO {

    @NotNull(message = "O campo é obrigatório!")
    @Min(value=1, message="A quantidade mínima é 1")
    @Max(value = 5, message = "O valor máximo é 5")
    private Integer strength;

}
