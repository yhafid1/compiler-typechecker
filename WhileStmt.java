// while loop stmt with a condition and body

public class WhileStmt extends Stmt {
    private Expr condition;
    private Stmt body;
    
    public WhileStmt(Expr condition, Stmt body) {
        this.condition = condition;
        this.body = body;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
      
        sb.append(getTabs(t)).append("while (").append(condition.toString(0)).append(") ");
        
        if (body instanceof BlockStmt) {
            sb.append(body.toString(t));
        } else {
            sb.append("\n").append(body.toString(t + 1));
        }
        
        return sb.toString();
    }
}