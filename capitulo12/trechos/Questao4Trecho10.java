/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 4
 * Trecho citado no texto do livro: não é um programa completo.
 */
public class UsuarioRepositorioEmMemoria implements Repositorio<Usuario> {

    private final Map<Integer, Usuario> dados = new TreeMap<>();
    private int proximoId = 1;

    @Override
    public Usuario incluir(Usuario u, String senha) {
        Senhas.validar(senha);
        boolean repetido = dados.values().stream().anyMatch(x -> x.login().equals(u.login()));
        if (repetido) {
            throw new DAOException("Já existe um usuário com esse login.");
        }
        Usuario novo = u.comId(proximoId++);
        dados.put(novo.id(), novo);
        return novo;
    }

    @Override
    public void alterar(Usuario u) {
        dados.put(u.id(), u);
    }

    @Override
    public boolean excluir(int id) {
        return dados.remove(id) != null;
    }

    @Override
    public Optional<Usuario> buscarPorId(int id) {
        return Optional.ofNullable(dados.get(id));
    }

    @Override
    public List<Usuario> listar() {
        return dados.values().stream().sorted(Comparator.comparing(Usuario::nome)).toList();
    }
}
