package netcusoft.gestao_vendav2.model.util;

import java.lang.reflect.Field;
import java.util.Set;
import org.reflections.ReflectionUtils;

public class SQLFormatoInserir<T> implements SQLFormato {

    private final Class<T> t;

    public SQLFormatoInserir(Class<T> t) {
        this.t = t;
    }

    @Override
    public String formato() {
        Set<Field> campos = ReflectionUtils.getFields(this.t, e -> true);

        StringBuilder atributos = new StringBuilder();
        StringBuilder pontos = new StringBuilder();

        try {
            for (Field campo : campos) {
                if (campo.getName().equalsIgnoreCase("id")) {
                    continue; // IGNORA ID
                }
                atributos.append(campo.getName()).append(",");
                pontos.append("?,");
            }

            String atributo = removerUltimoCaracter(atributos.toString());
            String ponto = removerUltimoCaracter(pontos.toString());

            String sql = String.format("INSERT INTO %s (%s) VALUES (%s)", t.getSimpleName().toLowerCase(), atributo, ponto);

            System.out.println("SQL: " + sql);
            return sql;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String removerUltimoCaracter(String texto) {
        if (!texto.isBlank()) {
            return texto.substring(0, texto.length() - 1);
        }
        throw new RuntimeException("Texto está vazio.");
    }
}
