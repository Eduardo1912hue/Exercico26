package org.example.exercico26.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Desenvolvedora {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdDesenvolvedora;

    private String nome;
    private String pais;
    private Integer anoFundacao;


}
