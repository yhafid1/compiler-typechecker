// ordered list of statements
import java.util.LinkedList;

public class StmtList extends Token {
    private LinkedList<Stmt> statements;
    
    public StmtList() {
        this.statements = new LinkedList<>();
    }
    
    
    public void addFirst(Stmt stmt) {
        statements.addFirst(stmt);
            }
    
    public boolean isEmpty() {
        return statements.isEmpty();
    }
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        for (Stmt stmt : statements) {
            sb.append(stmt.toString(t));
        }
        return sb.toString();
    }
}