// read input statements from list of name with commas

public class ReadStmt extends Stmt {
    private NameList names;
    
    public ReadStmt(NameList names) {
        this.names = names;
    }
    
    @Override
    public String toString(int t) {
       
        return getTabs(t) + "read(" + names.toString(0) + ");\n";
    }
}