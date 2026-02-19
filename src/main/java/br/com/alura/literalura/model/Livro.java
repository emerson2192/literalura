package br.com.alura.literalura.model;

import br.com.alura.literalura.dto.DadosAutor;
import br.com.alura.literalura.dto.DadosLivros;
import jakarta.persistence.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Entity
@Table(name = "livro")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(name = "download_count")
    private Integer downloadCount;
    @ManyToMany(cascade = {CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Autor> authors;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "livro_languages",
            joinColumns = @JoinColumn(name = "livro_id"))
    @Column(name = "language")
    private List<String> languages;

    @ElementCollection
    @CollectionTable(name = "livro_formats",
            joinColumns = @JoinColumn(name = "livro_id"))
    @MapKeyColumn(name = "format_key")
    @Column(name = "format_value")
    private Map<String, String> formats;
    ;


    public Livro(DadosLivros dados) {
        this.title = dados.title();
        this.languages = dados.languages();
        this.formats = dados.formats();

    }

    public Livro() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public Map<String, String> getFormats() {
        return formats;
    }

    public void setFormats(Map<String, String> formats) {
        this.formats = formats;
    }

    public Integer getDownloadCount() {
        return downloadCount;
    }

    public void setDownloadCount(Integer downloadCount) {
        this.downloadCount = downloadCount;
    }

    public List<Autor> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Autor> authors) {
        this.authors = authors;
    }

    @Override
    public String toString() {
        String nomesAutores = (authors != null) ?
                authors.stream().map(Autor::getName).collect(Collectors.joining(", ")) : "N/A";

        // Fazemos o mesmo para os idiomas para garantir que não vamos tocar na lista "viva" do Hibernate
        String idiomasS = (languages != null) ? String.join(", ", languages) : "N/A";

        return String.format(
                "\n---------- LIVRO ----------\n" +
                        "Título: %s\n" +
                        "Autores: [%s]\n" +
                        "Idiomas: [%s]\n" +
                        "Downloads: %d\n" +
                        "---------------------------\n",
                title, nomesAutores, idiomasS, downloadCount
        );
    }
}
