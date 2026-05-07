import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        ListaInvitados lista = new ListaInvitados();
        int comando;
        do {
            String[] comandos = { "1. Add guest", "2. Guest's position", "3. Delete guest",
                    "4. Sort list",
                    "5. Show list",
                    "6. Exit." };

            for (String string : comandos) {
                System.out.println(string);
            }
            System.out.println("Choose comand");
            comando = scan.nextInt();
            scan.nextLine();
            switch (comando) {
                case 1:
                    System.out.println("What is your name?");
                    String name = scan.nextLine();
                    System.out.println("How old are you?");
                    int age = scan.nextInt();
                    scan.nextLine();
                    Invitado i = new Invitado(name, age);
                    lista.addInvitado(i);
                    break;
                case 2:
                    System.out.println("Guest's name to get index >>>");
                    String nameToIndex = scan.nextLine();
                    int indexToShow = lista.getIndex(nameToIndex);
                    if (indexToShow != -1) {
                        System.out.println("Guest's index >>> " + (indexToShow + 1));
                    } else {
                        System.out.println("Guest doesnt exist");
                    }
                    break;
                case 3:
                    System.out.println("Guest's name to delete >>>");
                    String nameToDelete = scan.nextLine();
                    int index = lista.getIndex(nameToDelete);
                    if (index != -1) {
                        Invitado inv = lista.lista.get(index);
                        lista.lista.remove(inv);
                        System.out.println("Guest was deleted!");
                    } else {
                        System.out.println("This guest does not exist");
                    }
                    break;
                default:
                    break;

                case 4:
                    System.out.println("List sort.");
                    lista.sortInvitados();
                    System.out.println("Completado.");
                    break;

                case 5:
                    for (int j = 0; j < lista.lista.size(); j++) {
                        System.out.println(lista.lista.get(j).toString());
                    }
            }
        } while (comando != 7);

    }
}
