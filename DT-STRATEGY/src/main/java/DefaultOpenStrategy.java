public class DefaultOpenStrategy implements OpenStrategy{
    @Override
    public void open(String fileName) {
        System.out.printf("Open %s with method default %n",fileName);
    }
}
