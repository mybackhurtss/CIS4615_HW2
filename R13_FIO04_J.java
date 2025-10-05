// FIO04-J: Release resources when they are no longer needed

import java.io.FileNotFoundException;
import java.io.InputStreamReader;

public class R13_FIO04_J {
    public int processFile(String fileName) 
                throws IOException, FileNotFoundException {
        FileInputStream stream = new FileInputStream(fileName);
        BufferedReader bufRead =
            new BufferedReader (new InputStreamReader(stream));
        String line;
        while ((line = bufRead.readLine()) != null){
            sendLine(line);
        }
        return 1;
    }
}
