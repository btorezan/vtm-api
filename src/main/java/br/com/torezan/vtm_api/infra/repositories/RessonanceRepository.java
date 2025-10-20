package br.com.torezan.vtm_api.infra.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RessonanceRepository extends JpaRepository<RessonanceRepository, Long> {
}
