package br.com.alura.literalura.principal;

import br.com.alura.literalura.dto.DadosResposta;
import br.com.alura.literalura.model.Autor;
import br.com.alura.literalura.model.Livro;
import br.com.alura.literalura.repository.AutorRepositorio;
import br.com.alura.literalura.repository.LivroRepositorio;
import br.com.alura.literalura.service.ConsumoAPI;
import br.com.alura.literalura.service.ConverteDados;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Component
public class Principal {

    private final String ENDERECO = "https://gutendex.com";
    private Scanner leitor = new Scanner(System.in);
    private Autor   autor =  new Autor();
    private  Livro livros = new Livro();
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverteDados converso = new ConverteDados();
    @Autowired
    private AutorRepositorio repositorio;
    @Autowired
    private LivroRepositorio livroRepositorio;



    public void exibirMenu () {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Buscar livro pelo autor
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - listar autores vivos em um daterminado ano
                    5 - Lista de livros em um daterminado idioma
                    6 - Top 10 livros mais baixados 
                    7 - Estatisticas
                    
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1 -> livrosPeloAutorWeb();
                case 2 -> listaLivrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> autoreVivosPorPeriodo();
                case 5 -> livrosPoridioma();
                case 6 -> top10livros();
                case 7 -> estatisticasLivros();
                case 0 -> System.out.println("Saindo....;)");
                default -> System.out.println("Opção invalida");
            }
        }
    }


    @Transactional
    public void livrosPeloAutorWeb() {

        System.out.println("Digite o nome do autor");
        var nomeAutor = leitor.nextLine();

        var json = consumo.obterDados(
                ENDERECO + "/books?search=" + nomeAutor.replace(" ","%20"));

        DadosResposta dados = converso.obterDados(json, DadosResposta.class);

            dados.results().forEach(dadosLivro -> {


                List<Autor> autores = dadosLivro.authors()
                        .stream()
                        .map(a -> {
                            Autor autorExistente = repositorio.findByName(a.name());
                            if (autorExistente != null) {
                                return autorExistente; // Retorna o que já está no banco
                            } else {
                            // Se NÃO existe, nós criamos, SALVAMOS e retornamos o objeto salvo
                            Autor novoAutor = new Autor(a);
                            return repositorio.save(novoAutor);
                        }
//                            return new Autor(a); // Retorna um NOVO objeto (sem dar .save() aqui!)
                        })
                        .toList();


                Livro livro = new Livro(dadosLivro);

                livro.setAuthors(autores);

                livroRepositorio.save(livro);

                System.out.println("Salvo: " + livro.getTitle());
            });
        }


    private void listaLivrosRegistrados() {
       List<Livro> livroList = livroRepositorio.findAll();
       livroList.stream()
               .sorted(Comparator.comparing(Livro::getTitle,Comparator.nullsLast(Comparator.naturalOrder())))
               .forEach(System.out::println);

    }
    private void listarAutoresRegistrados() {
        List<Autor> autorList = repositorio.findAll();
        autorList.stream()
                .sorted(Comparator.comparing(Autor::getName,Comparator.nullsLast(Comparator.naturalOrder())))
                .forEach(System.out::println);

    }
    private void autoreVivosPorPeriodo() {
        System.out.println("Digite um ano para listarmos os autores vivos nesse périodo ");
       var ano =  leitor.nextInt();
       List<Autor> autorAno = repositorio.buscarAutoresVivosNoAno(ano);

       if(autorAno.isEmpty()){
           System.out.println("Nenhum altor encontrado!");
       }else{
           autorAno.forEach(System.out::println);
       }

    }
    public String converterIdiomaParaCodigo(String nomeIdioma) {

        for (Locale locale : Locale.getAvailableLocales()) {

            if (locale.getDisplayLanguage(new Locale("pt", "BR")).equalsIgnoreCase(nomeIdioma)) {
                return locale.getLanguage();
            }
        }

            return nomeIdioma;
        }

    private void livrosPoridioma() {
        System.out.println("Digite um idomas para o sistem buscar livros nesse lingua (ex.Português , Inglês");
        var idioma = leitor.nextLine().trim();
        var idiomaUsuario = converterIdiomaParaCodigo(idioma);

        List<Livro> idiomaLivro = livroRepositorio.findByIdioma(idiomaUsuario);

        if (idiomaLivro.isEmpty()){
            System.out.println("Nem um livro encontrado");
        }else{
            idiomaLivro.forEach(System.out::println);
        }

    }

    private void top10livros() {
        List<Livro> livroTop10 = livroRepositorio.findTop10ByOrderByDownloadCountDesc();
        System.out.println("O top 10  livros mais baixados são: ");
        livroTop10.forEach(System.out::println);
    }
    private void estatisticasLivros() {
        List<Livro> todos = livroRepositorio.findAll();
        IntSummaryStatistics est = todos.stream()
                .filter(l -> l.getDownloadCount() != null && l.getDownloadCount() > 0)
                .mapToInt(Livro::getDownloadCount)
                .summaryStatistics();

        System.out.println("Média de downloads: " + est.getAverage());
        System.out.println("Livro mais baixado: " + est.getMax());
        System.out.println("Livro menos baixado: " + est.getMin());
    }




}

