public class TxtOpenStrategy implements OpenStrategy{
    @Override
    public void open(String fileName) {
        System.out.printf("Open %s form Txt%n",fileName);

    }
}
