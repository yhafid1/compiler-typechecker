// list of expressions passed as function call args

import java.util.LinkedList;

public class ArgList extends Token {
    private LinkedList<Expr> args;
    
    public ArgList() {
        this.args = new LinkedList<>();
    }
    
    
    public ArgList prepend(Expr expr) {
        args.addFirst(expr);
        return this;
    }
    
    @Override
    public String toString(int t) {
        if (args.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.size(); i++) {
            Expr expr = args.get(i);
            
           
            if (expr instanceof IdName) {
                sb.append("(name: ").append(((IdName)expr).getId()).append(")");
            } else if (expr instanceof ArrayName) {
               
                sb.append("(name: ").append(expr.toString(0)).append(")");
            } else {
               
                sb.append(expr.toString(0));
            }
            
            if (i < args.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}