package prosit;

import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int nbrCages;
        String zooName;
        do {
            System.out.print("Donnez le nombre de cages : ");
            nbrCages = s.nextInt();
        } while (nbrCages <= 0);
        do {
            System.out.print("Donnez le nom du zoo : ");
            zooName = s.next();
        } while (zooName.isEmpty());

        System.out.println(zooName + " comporte " + nbrCages + " cages");
    }
}
