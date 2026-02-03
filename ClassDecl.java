//class declaration that wraps memeber declarations

public class ClassDecl extends Token {
    private String className;
    private MemberDecls members;
    
    public ClassDecl(String className, MemberDecls members) {
        this.className = className;
        this.members = members;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("class ").append(className).append(" {\n");
        
        sb.append(members.toString(t + 1));
        
        sb.append("}\n");
        
        return sb.toString();
    }
    
    public String typeCheck() throws LangException {
        return members.typeCheck();
    }
}