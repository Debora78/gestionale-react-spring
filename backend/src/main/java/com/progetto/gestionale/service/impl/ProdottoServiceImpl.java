package com.progetto.gestionale.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.progetto.gestionale.dto.ProdottoDTO;
import com.progetto.gestionale.entity.Prodotto;
import com.progetto.gestionale.repository.ProdottoRepository;
import com.progetto.gestionale.service.ProdottoService;
import com.progetto.gestionale.util.MapperUtils;

import jakarta.transaction.Transactional;

@Service
public class ProdottoServiceImpl implements ProdottoService {

    private final ProdottoRepository prodottoRepository;

    public ProdottoServiceImpl(ProdottoRepository prodottoRepository) {
        this.prodottoRepository = prodottoRepository;
    }

    @Override
    @Transactional
    public ProdottoDTO creaProdotto(ProdottoDTO prodottoDTO) {
        Prodotto prodotto = MapperUtils.toProdottoEntity(prodottoDTO);
        Prodotto prodottoSalvato = prodottoRepository.save(prodotto);
        return MapperUtils.toProdottoDTO(prodottoSalvato);
    }

    @Override
    @Transactional
    public List<ProdottoDTO> trovaTuttiProdotti() {
        return prodottoRepository.findAll()
                .stream()
                .map(MapperUtils::toProdottoDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public ProdottoDTO trovaProdottoPerId(Long id) {
        Prodotto prodotto = prodottoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato con id: " + id));
        return MapperUtils.toProdottoDTO(prodotto);
    }

    @Override
    @Transactional
    public ProdottoDTO aggiornaProdotto(Long id, ProdottoDTO dettagliProdotto) {
        Prodotto prodottoEsistente = prodottoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato con id: " + id));

        prodottoEsistente.setTitolo(dettagliProdotto.getTitolo());
        prodottoEsistente.setDescrizione(dettagliProdotto.getDescrizione());
        prodottoEsistente.setUrlImmagine(dettagliProdotto.getUrlImmagine());
        prodottoEsistente.setPrezzo(dettagliProdotto.getPrezzo());
        prodottoEsistente.setDisponibile(dettagliProdotto.getDisponibile());
        prodottoEsistente.setQuantitaMagazzino(dettagliProdotto.getQuantitaMagazzino());

        Prodotto prodottoAggiornato = prodottoRepository.save(prodottoEsistente);
        return MapperUtils.toProdottoDTO(prodottoAggiornato);
    }
}