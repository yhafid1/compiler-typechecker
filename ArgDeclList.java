// parameter list for method declarations

import java.util.LinkedList;

public class ArgDeclList extends Token {
    private LinkedList<ArgDecl> args;
    
    public ArgDeclList() {
        this.args = new LinkedList<>();
    }
    
    public ArgDeclList prepend(ArgDecl arg) {
        args.addFirst(arg);
        return this;
    }
    
    public boolean isEmpty() {
        return args.isEmpty();
    }
    
    @Override
    public String toString(int t) {
        if (args.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.size(); i++) {
            sb.append(args.get(i).toString(0));
            if (i < args.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}