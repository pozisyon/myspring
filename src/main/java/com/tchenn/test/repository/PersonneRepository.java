package com.tchenn.test.repository;
import com.tchenn.test.model.Personne;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface PersonneRepository extends JpaRepository <Personne, Long>{


}
