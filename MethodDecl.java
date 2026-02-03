//method declaration for return type, local var, and body

public class MethodDecl extends Token {
    private String returnType;
    private String name;
    private ArgDeclList params;
    private FieldDeclList localVars;
    private StmtList body;
    
    public MethodDecl(String returnType, String name, ArgDeclList params, 
                     FieldDeclList localVars, StmtList body) {
        this.returnType = returnType;
        this.name = name;
        this.params = params;
        this.localVars = localVars;
        this.body = body;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
        sb.append(getTabs(t)).append(returnType).append(" ").append(name);
        sb.append("(").append(params.toString(0)).append("){\n");
        
        sb.append(localVars.toString(t + 1));
        
        if (!localVars.isEmpty() && !body.isEmpty()) {
            sb.append("\n");
        }
        sb.append(body.toString(t + 1));
        
        sb.append(getTabs(t)).append("}\n");
        
        return sb.toString();
    }
}