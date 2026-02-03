// list of name for read stmt input
import java.util.LinkedList;

public class NameList extends Token {
    private LinkedList<Name> names;
    
    public NameList() {
        this.names = new LinkedList<>();
    }
    
    public NameList prepend(Name name) {
        names.addFirst(name);
        return this;
    }
    
    @Override
    public String toString(int t) {
        if (names.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            Name name = names.get(i);
            if (name instanceof IdName) {
                sb.append("(name: ").append(((IdName)name).getId()).append(")");
            } else if (name instanceof ArrayName) 
            {
                sb.append("(name: ").append(name.toString(0)).append(")");
            }
            if (i < names.size() - 1) 
            {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}