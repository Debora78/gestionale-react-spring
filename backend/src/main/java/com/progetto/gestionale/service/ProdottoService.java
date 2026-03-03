package com.progetto.gestionale.service;

import java.util.List;

import com.progetto.gestionale.dto.ProdottoDTO;

public interface ProdottoService {

    ProdottoDTO creaProdotto(ProdottoDTO prodottoDTO);

    List<ProdottoDTO> trovaTuttiProdotti();

    ProdottoDTO trovaProdottoPerId(Long id);

    ProdottoDTO aggiornaProdotto(Long id, ProdottoDTO dettagliProdotto);

}
