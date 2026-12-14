import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


            Scanner input = new Scanner(System.in);

            System.out.print("Unesite iznos: ");
            double iznos = Double.parseDouble(input.nextLine());

            ispisiPovratNovca(iznos);
        }

        private static void ispisiPovratNovca(double iznos) {
            double[] values = {500, 200, 100, 50, 20, 10, 5, 2, 1, 0.5, 0.2, 0.1, 0.05, 0.02, 0.01};

            int counter;

            for(int i = 0; i < values.length; i++) {
                counter = 0;
                while(iznos - values[i] > 0) {
                    counter++;
                    iznos -= values[i];
                }

                if(counter != 0) {
                    System.out.printf("%d * %.2f\n", counter, values[i]);
                }
            }
        }

}