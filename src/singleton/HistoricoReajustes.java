package singleton;

import java.util.ArrayList;
import java.util.List;

/** Singleton (eager): uma unica instancia guarda o historico da aplicacao. */
public final class HistoricoReajustes {

    private static final HistoricoReajustes INSTANCIA = new HistoricoReajustes();

    private final List<String> registros = new ArrayList<>();

    private HistoricoReajustes() {
    }

    public static HistoricoReajustes getInstancia() {
        return INSTANCIA;
    }

    public void registrar(String registro) {
        registros.add(registro);
    }

    public List<String> listar() {
        return List.copyOf(registros);
    }
}
