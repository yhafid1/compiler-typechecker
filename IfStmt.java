//if-else with optional else 

public class IfStmt extends Stmt {
    private Expr condition;
    private Stmt thenStmt;
    private Stmt elseStmt;  
    
    public IfStmt(Expr condition, Stmt thenStmt, Stmt elseStmt) {
        this.condition = condition;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
       
        sb.append(getTabs(t)).append("if (").append(condition.toString(0)).append(") ");
        
        
        if (thenStmt instanceof BlockStmt) {
            sb.append(thenStmt.toString(t));
        } else {
            sb.append("\n").append(thenStmt.toString(t + 1));
        }
        
       
        if (elseStmt != null) {
            sb.append(getTabs(t)).append("else ");
            
            if (elseStmt instanceof BlockStmt || elseStmt instanceof IfStmt) {
                sb.append(elseStmt.toString(t));
            } else {
                sb.append("\n").append(elseStmt.toString(t + 1));
            }
        }
        
        return sb.toString();
    }
}