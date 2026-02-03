//array field declaration   

public class ArrayFieldDecl extends Token {
    private String type;
    private String id;
    private int size;
    
    public ArrayFieldDecl(String type, String id, int size) {
        this.type = type;
        this.id = id;
        this.size = size;
    }
    
    @Override
    public String toString(int t) {
        return getTabs(t) + type + " " + id + "[" + size + "];\n";
    }
}