package com.progetto.gestionale.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.progetto.gestionale.entity.Prodotto;

/* Prodotto è la classe che rappresenta il prodotto nel database e Long è il tipo della chiave primaria cioè l'identificativo univoco del prodotto */
@Repository
public interface ProdottoRepository extends JpaRepository<Prodotto, Long> {
    

}
