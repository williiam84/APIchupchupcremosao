package com.apitalita.demo.service;

import com.apitalita.demo.model.Cupom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CupomRepository extends JpaRepository<Cupom,Long> {
}
