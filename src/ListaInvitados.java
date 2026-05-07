import java.util.ArrayList;

public class ListaInvitados {
    public ArrayList<Invitado> lista;

    public ListaInvitados() {
        this.lista = new ArrayList<Invitado>();
    }

    public void addInvitado(Invitado i) {
        if (i.getEdad() < 18) {
            System.out.println("*** The guerst is too young to enter. ***");
            return;
        }
        if (!this.lista.contains(i)) {
            lista.add(i);
            System.out.println("*** The guest was added to the list ***");
        } else {
            System.out.println("*** The guest is already in the list ***");
        }
    }

    public void sortInvitados() {
        lista.sort((obj1, obj2) -> {
            int comp = obj1.getNombre().compareTo(obj2.getNombre());
            return (comp != 0) ? comp : Integer.compare(obj1.getEdad(), obj2.getEdad());
        });

    }

    public int getIndex(String name) {
        // int left = 0, right = lista.size() - 1;

        // while (right >= left) {
        // int mid = (left + right) / 2;
        // int comp = lista.get(mid).getNombre().compareTo(name);
        // if (comp == 0) {
        // return mid;
        // }
        // if (comp < 0) {
        // left = mid + 1;
        // } else {
        // right = mid - 1;
        // }
        // }

        // return -1;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombre().equals(name)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < lista.size(); i++) {
            result += lista.get(i).toString();
        }

        return result;
    }

}
