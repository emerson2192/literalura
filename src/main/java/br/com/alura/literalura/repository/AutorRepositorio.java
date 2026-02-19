package br.com.alura.literalura.repository;

import br.com.alura.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AutorRepositorio extends JpaRepository<Autor,Long> {
    Autor findByName(String name);
    @Query("SELECT a FROM Autor a WHERE a.birthyear <= :ano AND (a.deathyear >= :ano OR a.deathyear IS NULL)")
    List<Autor> buscarAutoresVivosNoAno(Integer ano);
}
