/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.5 — Chamando métodos pela reflexão: um executor de testes
 * No livro: arquivo Executor.java
 */
package exemplo05;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Executor {

    public static void executar(Class<?> classeDeTeste) throws ReflectiveOperationException {
        List<Method> testes = Arrays.stream(classeDeTeste.getDeclaredMethods())
                .filter(m -> m.isAnnotationPresent(Teste.class))
                .sorted(Comparator.comparing(Method::getName))
                .toList();

        int passaram = 0;
        for (Method teste : testes) {
            Object instancia = classeDeTeste.getDeclaredConstructor().newInstance();
            try {
                teste.invoke(instancia);
                IO.println("[OK]    " + teste.getName());
                passaram++;
            } catch (InvocationTargetException e) {
                Throwable causa = e.getCause();
                IO.println("[FALHA] " + teste.getName() + ": "
                        + causa.getClass().getSimpleName() + " — " + causa.getMessage());
            }
        }
        IO.println(passaram + " de " + testes.size() + " teste(s) passaram.");
    }
}
