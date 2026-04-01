package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.models.Diretor;
import com.example.demo.models.Filme;
import com.example.demo.repositories.DiretorRepository;
import com.example.demo.repositories.FilmeRepository;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(
            @Autowired FilmeRepository filmeRepository,
            @Autowired DiretorRepository diretorRepository) {
        return args -> {

            System.out.println("*** INSERINDO FILMES ***");
            Filme f1 = Filme.builder().titulo("Matrix").duracao(136).build();
            Filme f2 = Filme.builder().titulo("Titanic").duracao(195).build();
            Filme f3 = Filme.builder().titulo("Mad Max").duracao(120).build();

            f1 = filmeRepository.save(f1);
            f2 = filmeRepository.save(f2);
            f3 = filmeRepository.save(f3);

            System.out.println("*** FILMES COM DURAÇÃO > 130 ***");
            List<Filme> filmes = filmeRepository.findByDuracaoGreaterThan(130);
            filmes.stream().map(Filme::getTitulo).forEach(System.out::println);

            System.out.println("\n*** FILMES COM DURAÇÃO <= 130 ***");
            filmes = filmeRepository.findByDuracaoLessThanEqual(130);
            filmes.stream().map(Filme::getTitulo).forEach(System.out::println);

            System.out.println("\n*** FILMES QUE COMEÇAM COM 'Ma' ***");
            filmes = filmeRepository.findByTituloStartingWith("Ma");
            filmes.stream().map(Filme::getTitulo).forEach(System.out::println);
       
            System.out.println("\n*** INSERINDO DIRETORES ***");
            Diretor d1 = Diretor.builder().nome("Wachowski").build();
            Diretor d2 = Diretor.builder().nome("James Cameron").build();

            d1 = diretorRepository.save(d1);
            d2 = diretorRepository.save(d2);

         
            f1.setDiretor(d1);
            f3.setDiretor(d1);
            f2.setDiretor(d2);

            filmeRepository.save(f1);
            filmeRepository.save(f2);
            filmeRepository.save(f3);

            System.out.println("\n*** DIRETORES QUE COMEÇAM COM 'Ja' ***");
            List<Diretor> diretores = diretorRepository.findByNomeStartingWith("Ja");
            diretores.stream().map(Diretor::getNome).forEach(System.out::println);

            System.out.println("\n*** BUSCAR DIRETOR COM FILMES (Wachowski) ***");
            Diretor diretor = diretorRepository.buscarDiretorComFilmes(d1.getId()).orElse(null);
            if (diretor != null) {
                System.out.println("Diretor: " + diretor.getNome());
                System.out.println("Filmes:");
                diretor.getFilmes().forEach(f -> System.out.println(" - " + f.getTitulo()));
            } else {
                System.out.println("Diretor não encontrado!");
            }
        };
    }
}