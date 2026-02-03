//block stmts with field decls

public class BlockStmt extends Stmt {
    private FieldDeclList fields;
    private StmtList stmts;
    
    public BlockStmt(FieldDeclList fields, StmtList stmts) {
        this.fields = fields;
        this.stmts = stmts;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
      
        sb.append(getTabs(t)).append("{\n");

        
        sb.append(fields.toString(t + 1));
        
       
        if (!fields.isEmpty() && !stmts.isEmpty()) {
            sb.append("\n");
        }
        sb.append(stmts.toString(t + 1));
        
        
        sb.append(getTabs(t)).append("}\n");
        
        return sb.toString();
    }
}