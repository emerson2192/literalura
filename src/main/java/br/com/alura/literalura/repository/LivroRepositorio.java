package br.com.alura.literalura.repository;


import br.com.alura.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LivroRepositorio extends JpaRepository<Livro,Long> {
    @Query("SELECT l FROM Livro l WHERE :idioma MEMBER OF l.languages")
    List<Livro> findByIdioma(String idioma);
    List<Livro> findTop10ByOrderByDownloadCountDesc();
}
