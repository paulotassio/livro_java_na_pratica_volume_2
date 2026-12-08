/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.8 — Limitações dos genéricos
 */
class Fabrica<T> {
    T criar() {
        return new T();
    }
}

void main() {
}
