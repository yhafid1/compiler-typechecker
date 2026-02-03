//(name--)

public class DecrementStmt extends Stmt {
    private Name name;
    
    public DecrementStmt(Name name) {
        this.name = name;
    }
    
    @Override
public String toString(int t) {
    String nameStr = name.toString(0);
    
    
    if (nameStr.startsWith("(name: ") && nameStr.endsWith(")")) {
        nameStr = nameStr.substring(7, nameStr.length() - 1);
    }
    
    return getTabs(t) + nameStr + "--;\n";
}
}