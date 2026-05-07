public class Invitado {
    public String nombre;
    public int edad;

    public Invitado(String n, int e) {
        this.nombre = n;
        this.edad = e;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || this.getClass() != obj.getClass())
            return false;

        Invitado aux = (Invitado) obj;
        return this.edad == aux.getEdad() && this.nombre.equals(aux.getNombre());
    }

    @Override
    public String toString() {
        String result = "Name >>> " + this.getNombre() + "\n" + "Age >>> " + String.valueOf(this.getEdad()) + "\n";
        return result;
    }

}