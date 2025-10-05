// SER00-J: Enable serialization compatibility during class evolution
// Compliant Solution: Class has explicit serialVersionUID that contains
//                     a number unique to this version of the class.

import java.io.Serializable;

public class R14_SER00_J implements Serializable {
    private static final long serialVersionUID = 24L;

    int numOfWeapons = 10;

    public String toString(){
        return String.valueOf(numOfWeapons);
    }
}
