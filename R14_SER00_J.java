// SER00-J: Enable serialization compatibility during class evolution

import java.io.Serializable;

public class R14_SER00_J implements Serializable {
    int numOfWeapons = 10;

    public String toString(){
        return String.valueOf(numOfWeapons);
    }
}
