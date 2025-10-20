package br.com.torezan.vtm_api.app.controllers;

import br.com.torezan.vtm_api.app.dtos.CharacterDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/characters")
public class CharacterController {
    @PostMapping
    public String addCharacter(@Valid @RequestBody CharacterDTO characterDTO){
        return "ok";
    }

    @GetMapping
    public String findAllCharacters(){
        return "ok";
    }

    @GetMapping("/{id}")
    public String getCharacterById(@PathVariable Long id){
        return "ok";
    }

}
