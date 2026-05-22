public class WordOpenStrategy implements OpenStrategy{
    @Override
    public void open(String fileName) {
        System.out.printf("Open %s form word%n",fileName);
    }
}
