import java.util.Scanner;

public class FileOpener {

    private OpenStrategy openStrategy;
    public void open(String filename){
        openStrategy.open(filename);
    }

    public void setOpenStrategy(OpenStrategy openStrategy){
        this.openStrategy = openStrategy;
    }


}
