/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 2
 * No livro: arquivo JPA.java
 */
package questao2;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class JPA {

    private static final Logger LOG_DO_HIBERNATE = Logger.getLogger("org.hibernate");
    private static EntityManagerFactory fabrica;

    private JPA() {
    }

    public static EntityManagerFactory fabrica() {
        if (fabrica == null) {
            LOG_DO_HIBERNATE.setLevel(Level.SEVERE);
            fabrica = new PersistenceConfiguration("escola")
                    .managedClass(Aluno.class)
                    .property(PersistenceConfiguration.JDBC_DRIVER, "org.sqlite.JDBC")
                    .property(PersistenceConfiguration.JDBC_URL, "jdbc:sqlite:escola-jpa.db")
                    .property(PersistenceConfiguration.SCHEMAGEN_DATABASE_ACTION, "drop-and-create")
                    .property("hibernate.show_sql", "true")
                    .property("hibernate.dialect", "org.hibernate.community.dialect.SQLiteDialect")
                    .property("hibernate.column_ordering_strategy", "legacy")
                    .createEntityManagerFactory();
        }
        return fabrica;
    }

    public static void fechar() {
        if (fabrica != null) {
            fabrica.close();
            fabrica = null;
        }
    }
}
