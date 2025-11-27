/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_programacion_grupo5;

/**
 *
 * @author IAN
 */

public class ClaseBaile {

    String[] espacios = new String[30];

    public boolean registrar(String id) {
        for (int i = 0; i < espacios.length; i++) {
            if (espacios[i] == null) 
            {
                espacios[i] = id;
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int pos) {
        if (pos >= 0 && pos < espacios.length) {
            espacios[pos] = null;
            return true;
        }
        return false;
    }

    public String mostrar() {
        String texto = "CLASE DE BAILE\n\n";
        for (int i = 0; i < espacios.length; i++) {
            if (espacios[i] == null) {
                texto += (i + 1) + ") Disponible\n";
            } 
            else {
                texto += (i + 1) + ") " + espacios[i] + "\n";
            }
        }
        return texto;
    }
}
