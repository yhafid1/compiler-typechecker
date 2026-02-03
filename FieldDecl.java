//field variable declaration

public class FieldDecl extends Token {
    private boolean isFinal;
    private String type;
    private String id;
    private Expr initExpr; 
    
    public FieldDecl(boolean isFinal, String type, String id, Expr initExpr) {
        this.isFinal = isFinal;
        this.type = type;
        this.id = id;
        this.initExpr = initExpr;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
        sb.append(getTabs(t));
        
        
        if (isFinal) {
            sb.append("final ");
        }
        
       
        sb.append(type).append(" ").append(id);
        
        
        if (initExpr != null) {
            sb.append(" = ").append(initExpr.toString(0));
        }
        
        sb.append(";\n");
        
        return sb.toString();
    }
}