import java.util.Random;

public class Lottozahlen {
    public static void main(String[] args) {

        Random random = new Random();


        int [] Lottozahlen = new int[6];

        for(int i = 0; i < Lottozahlen.length; i++) {


            Lottozahlen[i] = random.nextInt(49) + 1;


        }

        for(int l = 0; l < Lottozahlen.length; l++) {

            System.out.println("Lottozahl " + l + " ist gleich: " + Lottozahlen[l]);

        }

    }
}
