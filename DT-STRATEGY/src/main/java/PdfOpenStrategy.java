public class PdfOpenStrategy implements OpenStrategy{
    @Override
    public void open(String fileName) {
        System.out.printf("Open %s form Pdf%n",fileName);

    }
}
