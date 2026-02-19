package br.com.alura.literalura.model;


import br.com.alura.literalura.dto.DadosAutor;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "autor")
public class Autor {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    @ManyToMany(mappedBy = "authors")
    private List<Livro> livros;
    @Column(name = "birth_year")
    private Integer birthyear;
    @Column(name = "death_year")
    private Integer deathyear;



    public Autor(DadosAutor dados) {
        this.deathyear = dados.death_year();
        this.birthyear = dados.birth_year();
        this.name = dados.name();
    }
    public Autor(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public Integer getBirthyear() {
        return birthyear;
    }

    public void setBirthyear(Integer birthyear) {
        this.birthyear = birthyear;
    }

    public Integer getDeathyear() {
        return deathyear;
    }

    public void setDeathyear(Integer deathyear) {
        this.deathyear = deathyear;
    }

    @Override
    public String toString() {
        return
                "name='" + name + '\'' +
                ", birth_year=" + birthyear +
                ", death_year=" + deathyear;
    }
}



