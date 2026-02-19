package br.com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonAlias; // Importante!
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosLivros(
        Integer id,
        String title,
        List<DadosAutor> authors,
        List<String> languages,
        Map<String, String> formats,
        @JsonAlias("download_count") Integer downloadCount
) {
}
