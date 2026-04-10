package parkcontrol;

public class TestParking {
    public static void main(String[] args) {

        Vehicule[] v = new Vehicule[4];

        v[0] = new Voiture("12A34", "Renault", 5);
        v[1] = new Voiture("56B78", "Peugeot", 3);
        v[2] = new Moto("99C11", "Honda", true);
        v[3] = new Camion("44D55", "Mercedes", 12.5);

        System.out.println("=== Tous les véhicules ===");
        for (Vehicule vehicule : v) {
            vehicule.stationner();
            vehicule.afficher();
            System.out.println("---");
        }
        				//By Anas Lafraoui37
        System.out.println("=== Voitures uniquement ===");
        for (Vehicule vehicule : v) {
            if (vehicule instanceof Voiture) {
                vehicule.afficher();
            }
        }

        Vehicule x = new Moto("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Downcasting impossible : x n'est pas une Voiture.");
        }
    }
	                             //By Anas Lafraoui37
}