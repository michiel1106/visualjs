package bikerboys.visualjs.datastructs;

import java.util.List;
import java.util.Map;

public class Recipe {
    public boolean shaped;
    public String outputItem;
    public int count;
    public List<String> shape;
    public Map<String, String> keyMap;
    public String rawCode;

    public Recipe(String rawCode) {
        this.rawCode = rawCode;
    }
}
