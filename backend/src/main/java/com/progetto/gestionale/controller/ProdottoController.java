package com.progetto.gestionale.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.progetto.gestionale.dto.ProdottoDTO;
import com.progetto.gestionale.service.ProdottoService;

@RestController
@RequestMapping("/api/prodotti")
public class ProdottoController {

    private final ProdottoService prodottoService;

    public ProdottoController(ProdottoService prodottoService){
        this.prodottoService = prodottoService;
    }

    /**
     * Questo è il metodo che mi da tutti i prodotti
     * @return lista di ProdottoDTO
     */
    @GetMapping
    public ResponseEntity<List<ProdottoDTO>> tuttiProdotti(){
        List<ProdottoDTO> tuttiProdotti = prodottoService.trovaTuttiProdotti();
        return ResponseEntity.ok(tuttiProdotti);
    }

    /**
     * Questo è il metodo per creare un nuovo prodotto
     */
    @PostMapping
    public ResponseEntity<ProdottoDTO> creaProdotto(@RequestBody ProdottoDTO prodottoDTO) {
        ProdottoDTO nuovoProdotto = prodottoService.creaProdotto(prodottoDTO);
        return new ResponseEntity<>(nuovoProdotto, HttpStatus.CREATED);
    }

    /**
     * Questo è il metodo per ottenere un prodotto per ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProdottoDTO> trovaProdotto(@PathVariable Long id) {
        ProdottoDTO prodotto = prodottoService.trovaProdottoPerId(id);
        return ResponseEntity.ok(prodotto);
    }

    /**
     * Questo è il metodo per aggiornare un prodotto
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProdottoDTO> aggiornaProdotto(
            @PathVariable Long id,
            @RequestBody ProdottoDTO prodottoDTO) {
        ProdottoDTO prodottoAggiornato = prodottoService.aggiornaProdotto(id, prodottoDTO);
        return ResponseEntity.ok(prodottoAggiornato);
    }
}