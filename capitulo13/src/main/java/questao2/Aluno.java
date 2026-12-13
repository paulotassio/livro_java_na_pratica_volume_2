/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 2
 * No livro: arquivo Aluno.java
 */
package questao2;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;
    private double nota;

    @Enumerated(EnumType.STRING)
    private Situacao situacao;

    protected Aluno() {
    }

    public Aluno(String nome, double nota) {
        this.nome = nome;
        setNota(nota);
    }

    public void setNota(double nota) {
        this.nota = nota;
        situacao = nota >= 7 ? Situacao.APROVADO : nota >= 4 ? Situacao.RECUPERACAO : Situacao.REPROVADO;
    }

    public Situacao getSituacao() {
        return situacao;
    }
}
