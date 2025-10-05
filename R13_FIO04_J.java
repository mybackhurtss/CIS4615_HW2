// FIO04-J: Release resources when they are no longer needed
// Compliant Solution: Release all acquired resources, regardless of
//                     possible

import java.io.FileNotFoundException;
import java.io.InputStreamReader;

public class R13_FIO04_J {
    public int processFile(String fileName) 
                throws IOException, FileNotFoundException {
        try{
            final FileInputStream stream = new FileInputStream(fileName);
            try{
                final BufferedReader bufRead =
                    new BufferedReader(new InputStreamReader(stream));

                String line;
                while ((line = bufRead.readLine()) != null){
                    sendLine(line);
                }
            } //end try
            finally {
                if (stream != null){
                    try{
                        stream.close();
                    }
                    catch (IOException e){
                        // Forward to handler
                    }
                }
            } //end finally
        } //end try
        catch (IOException e){
            // Forward to handler
        }
    } //end processFile()
}
