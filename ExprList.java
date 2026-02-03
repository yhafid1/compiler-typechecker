// list of expressions for print/printline
 
import java.util.LinkedList;

public class ExprList extends Token {
    private LinkedList<Expr> exprs;
    
    public ExprList() {
        this.exprs = new LinkedList<>();
    }
    
    public ExprList prepend(Expr expr) {
        exprs.addFirst(expr);
        return this;
    }
    
    @Override
    public String toString(int t) {
        if (exprs.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < exprs.size(); i++) {
            Expr expr = exprs.get(i);
            
            if (expr instanceof IdName) {
                sb.append("(name: ").append(((IdName)expr).getId()).append(")");
            } else if (expr instanceof ArrayName) {
                sb.append("(name: ").append(expr.toString(0)).append(")");
            } else {
                sb.append(expr.toString(0));
            }
            
            if (i < exprs.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}