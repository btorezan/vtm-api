package br.com.torezan.vtm_api.infra.repositories;

import br.com.torezan.vtm_api.domain.entities.Advantage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdvantageRepository extends JpaRepository<Advantage, Long> {
}
