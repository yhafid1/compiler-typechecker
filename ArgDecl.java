//single method parameter 
public class ArgDecl extends Token {
    private String type;
    private String id;
    private boolean isArray;
    
    public ArgDecl(String type, String id, boolean isArray) {
        this.type = type;
        this.id = id;
        this.isArray = isArray;
    }
    
    @Override
    public String toString(int t) {
        if (isArray) {
        return type + "[] " + id;
            } else {
            return type + " " + id;
        }
    }
}