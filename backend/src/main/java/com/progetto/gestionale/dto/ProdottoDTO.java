package com.progetto.gestionale.dto;

import java.time.LocalDateTime;

public class ProdottoDTO {

    private Long id;

    private String titolo;

    private String descrizione;

    private String urlImmagine;

    private Double prezzo;

    private Boolean disponibile;

    private Long quantitaMagazzino;

    private LocalDateTime dataCreazione;

    private LocalDateTime dataUltimoAggiornamento;


    public Long getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public String getUrlImmagine() {
        return urlImmagine;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public Boolean getDisponibile() {
        return disponibile;
    }

    public Long getQuantitaMagazzino() {
        return quantitaMagazzino;
    }

    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public LocalDateTime getDataUltimoAggiornamento() {
        return dataUltimoAggiornamento;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setUrlImmagine(String urlImmagine) {
        this.urlImmagine = urlImmagine;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

    public void setDisponibile(Boolean disponibile) {
        this.disponibile = disponibile;
    }

    public void setQuantitaMagazzino(Long quantitaMagazzino) {
        this.quantitaMagazzino = quantitaMagazzino;
    }

    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public void setDataUltimoAggiornamento(LocalDateTime dataUltimoAggiornamento) {
        this.dataUltimoAggiornamento = dataUltimoAggiornamento;
    }
}
