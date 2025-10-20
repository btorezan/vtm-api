package br.com.torezan.vtm_api.domain.entities;

import br.com.torezan.vtm_api.domain.enums.AdvantagesTypeENUM;
import jakarta.persistence.Entity;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Advantage {
    private AdvantagesTypeENUM advantagesTypeENUM;
    private String name;
    private String description;
    private List<AdvantageBonus> advantageBonusList;
}
