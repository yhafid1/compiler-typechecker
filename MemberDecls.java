//holds class members, fields first then methods

public class MemberDecls extends Token {
    private FieldDeclList fields;
    private MethodDeclList methods;

    public void prependField(Token field) {
    fields.prepend(field);
}    
    public MemberDecls(FieldDeclList fields, MethodDeclList methods) {
        this.fields = fields;
        this.methods = methods;
    }
    
    @Override
    public String toString(int t) {
        StringBuilder sb = new StringBuilder();
        
        sb.append(fields.toString(t));
        
        sb.append(methods.toString(t));
        
        return sb.toString();
    }

    public String typeCheck() throws LangException {
        fields.typeCheck();
        methods.typeCheck();
        return "";
    }
}