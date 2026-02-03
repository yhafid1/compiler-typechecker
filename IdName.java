public class IdName extends Name {
    private String id;
    
    public IdName(String id) {
        this.id = id;
    }
    
    public String getId() {
        return id;
    }
    
@Override
    public String toString(int t) {
        return "(name: " + id + ")";
    }
 
    public FullType typeCheck() throws LangException {
        return symbolTable.get(id);
    }
}