//list of field decls

import java.util.LinkedList;

public class FieldDeclList extends Token {
    private LinkedList<Token> fields;  
    
    public FieldDeclList() {
        this.fields = new LinkedList<>();
    }
    
    public FieldDeclList prepend(Token field) {
        fields.addFirst(field);
        return this;
    }
    
    public boolean isEmpty() {
        return fields.isEmpty();
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        for (Token field : fields) {
            sb.append(field.toString(t));
        }
        return sb.toString();
    }

    public String typeCheck() throws LangException {
    // TODO: Will implement in Batch 2
    return "";
    }
}