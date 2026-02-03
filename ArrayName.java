public class ArrayName extends Name {
    private String id;
    private Expr index;
    
    public ArrayName(String id, Expr index) {
        this.id = id;
        this.index = index;
    }
    
    public String getId() {
        return id;
    }
    
    @Override
    public String toString(int t) {
        // Format: id[expr]
        return id + "[" + index.toString(0) + "]";  
    }
}