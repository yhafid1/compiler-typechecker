// list of method declarations 

import java.util.LinkedList;

public class MethodDeclList extends Token {
    private LinkedList<MethodDecl> methods;
    
    public MethodDeclList() {
        this.methods = new LinkedList<>();
    }
    
    public MethodDeclList prepend(MethodDecl method) {
        methods.addFirst(method);
        return this;
    }
    
    public boolean isEmpty() {
        return methods.isEmpty();
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        for (MethodDecl method : methods) {
            sb.append(method.toString(t));
        }
        return sb.toString();
    }

    public String typeCheck() throws LangException {
    // TODO: Will implement in Batch 2
    return "";
    }
}