public class DispositivoSeguro {
    private String nombre;
    private String DireccionIP;
    private int nivelRiesgo;
    private boolean activo;

    public DispositivoSeguro() {
    }

    public DispositivoSeguro(String nombre, String direccionIP, int nivelRiesgo, boolean activo) {
        this.nombre = nombre;
        this.DireccionIP = direccionIP;
        this.nivelRiesgo = nivelRiesgo;
        this.activo = activo;
    }


    public String setNombre(String nombre) {
        if (nombre == null) {
            return "No se permiten nulos en un mensaje";
        }
        if (nombre.length() < 2) {
            return "El nombre no puede tener menos de 2 caracteres";
        }
        this.nombre = nombre;
        return "El nombre ha sido actualizado";
    }

    public String getNombre() {
        return nombre;
    }


    public String getDireccionIP() {
        return DireccionIP;
    }

    public String setDireccionIP(String direccionIP) {
        if (direccionIP == null) {
            return "La dirección IP no puede ser nula";
        }

        if (direccionIP.length() <= 7) {
            return "La dirección IP debe tener más de 7 caracteres";
        }
        this.DireccionIP = direccionIP;
        return "Dirección IP actualizada correctamente";
    }


    public int getNivelRiesgo() {
        return nivelRiesgo;
    }

    public String setNivelRiesgo(int nivel) {
        if (nivel >= 1 && nivel <= 10) {
            this.nivelRiesgo = nivel;
            return "Nivel de riesgo actualizado";
        } else {
            return "Nivel fuera de rango";
        }
    }


    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean getActivo() {
        return activo;
    }
}