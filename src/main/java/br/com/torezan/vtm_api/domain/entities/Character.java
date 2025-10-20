package br.com.torezan.vtm_api.domain.entities;

import br.com.torezan.vtm_api.domain.enums.GenerationENUM;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String player;
    private String chronicle;
    private String concept;
    private String ambition;
    private Predator predator;
    private String sire;
    private Clan clan;
    private GenerationENUM generationENUM;
    //attributes
    //physical
    private Integer strength;
    private Integer dexterity;
    private Integer stamina;
    //social
    private Integer charisma;
    private Integer manipulation;
    private Integer composure;
    //mental
    private Integer intelligence;
    private Integer wits;
    private Integer resolve;
    //skills
    //physical
    private Integer athletics;
    private Integer brawl;
    private Integer craft;
    private Integer drive;
    private Integer firearms;
    private Integer melee;
    private Integer stealth;
    private Integer survival;
    //social
    private Integer animalKen;
    private Integer etiquette;
    private Integer insight;
    private Integer intimidation;
    private Integer leadership;
    private Integer performance;
    private Integer persuasion;
    private Integer streetwise;
    private Integer subterfuge;
    //mental
    private Integer academics;
    private Integer awareness;
    private Integer finance;
    private Integer investigation;
    private Integer medicine;
    private Integer occult;
    private Integer politics;
    private Integer science;
    private Integer technology;

    private Integer health;
    private Integer willpower;
    private Integer humanity;

    private Ressonance ressonance;
    private Integer hunger;

    private String chronicleTenets;
    private String touchstonesAndConvictions;

    private Integer bloodPotency;
    private Integer bloodSurge;
    private Integer mendAmount;
    private Integer powerBonus;
    private Integer reuseReRoll;
    private Integer feedingPenalty;
    private Integer baneSeverity;

    private Integer totalExperience;
    private Integer spentExperience;

    private String trueAge;
    private String apparentAge;
    private String dateOfBirth;
    private String dateOfDeath;
    private String appearance;
    private String distinguishingFeatures;
    private String history;

    private List<Advantage> advantageList;

    private String notes;

}
