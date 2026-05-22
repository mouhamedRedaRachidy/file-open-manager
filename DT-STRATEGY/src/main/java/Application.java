import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        System.out.println("Init app");

        FileOpener fileOpener = new FileOpener();

        Scanner sc = new Scanner(System.in);

        Map<String, OpenStrategy> properties = new HashMap<>();

        properties.put("pdf", new PdfOpenStrategy());
        properties.put("word", new WordOpenStrategy());
        properties.put("txt", new TxtOpenStrategy());

        // Strategy par défaut
        OpenStrategy defaultStrategy = new TxtOpenStrategy();

        while (true) {

            System.out.println("Enter methode open (pdf, txt, word) :");

            String st = sc.nextLine();

            if (!properties.containsKey(st)) {
                System.out.println("Error: strategy not found, using default strategy (txt)");
            }

            OpenStrategy strategy =
                    properties.getOrDefault(st, defaultStrategy);

            fileOpener.setOpenStrategy(strategy);

            fileOpener.open("docPdf");
        }
    }
}