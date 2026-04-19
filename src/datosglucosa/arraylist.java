package datosglucosa;


import java.util.ArrayList;
import java.time.LocalDate;

public class arraylist {

    private ArrayList<registro> lista = new ArrayList<>();

    public void agregar(String nombre, double glucosa, LocalDate fecha) {
        lista.add(new registro(nombre, glucosa, fecha));
    }

    public ArrayList<registro> getLista() {
        return lista;
    }
}

