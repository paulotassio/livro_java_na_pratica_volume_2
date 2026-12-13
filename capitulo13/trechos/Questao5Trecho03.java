/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String login;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    @Enumerated(EnumType.STRING)
    private EstadoCivil estadoCivil;

    private String cidade;
    private String sal;
    private String senha;

    protected Usuario() {
    }

    // construtor com as mesmas validações do record, getters dos dados públicos e:
    void definirSenha(String sal, String resumo) {
        this.sal = sal;
        this.senha = resumo;
    }

    boolean confereSenha(String senhaDigitada) {
        return Senhas.resumo(senhaDigitada, sal).equals(senha);
    }
}
