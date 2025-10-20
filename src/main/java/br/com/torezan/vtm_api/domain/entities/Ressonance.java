package br.com.torezan.vtm_api.domain.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Ressonance{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String humor;
    private String element;
    private String jungianFunction;
    private String hormone;
    private String emotionsAndConditions;
    private List<Dyscrasia> dyscrasias;
    private List<Discipline> disciplines;
}
