package folhadepagamento;

import java.util.ArrayList;
import java.util.List;

public class ListaColaboradores {

    // lista de cadastro com todos os tipos
    public static List<Colaborador> cadastro = new ArrayList<>();

    public static boolean matriculaExiste(int matricula) {
        for (Colaborador c : cadastro) {
            if (c.getMatricula() == matricula) {
                return true;
            }
        }
        return false;
    }

}
