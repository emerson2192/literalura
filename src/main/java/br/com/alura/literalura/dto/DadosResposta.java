package br.com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosResposta(Integer count,
                            String next,
                            String previous,
                            List<DadosLivros> results) {}
