package br.com.torezan.vtm_api.domain.entities;

import br.com.torezan.vtm_api.domain.enums.DisciplineTypeENUM;
import jakarta.persistence.Entity;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Discipline {
    Long id;
    String introduction;
    String nicknames;
    String description;
    DisciplineTypeENUM disciplineTypeENUM;
    String masqueradeThreat;
    String bloodRessonance;
    List<Power> powerList;
}
