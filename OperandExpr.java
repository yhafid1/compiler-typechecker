// represents int, float, char, string, and bool. i added type annotations to help me when i was generating output

public class OperandExpr extends Expr {
    private String type;  
    private Object value; 
    
    public OperandExpr(int value) {
        this.type = "int";
        this.value = value;
    }
    
    public OperandExpr(double value) {
        this.type = "float";
        this.value = value;
    }
    
    public OperandExpr(boolean value) {
        this.type = "bool";
        this.value = value;
    }
    
    public OperandExpr(String value, String type) {
        this.type = type;  // "char" or "string"
        this.value = value;
    }
    
@Override
public String toString(int t) {
    switch(type) {
        case "int":
            return "(int: " + String.valueOf((int)value) + ")";
        case "float":
            return "(float: " + String.valueOf((double)value) + ")";
        case "bool":
            return "(bool: " + ((boolean)value ? "true" : "false") + ")";
        case "char":
            return "(char: " + (String)value + ")";
        case "string":
            return "(string: " + (String)value + ")";
        default:
            return "";
    }
}

public FullType typeCheck() throws LangException {
        switch(type) {
            case "int":
                return new FullType(Type.INT, false, false);
            case "float":
                return new FullType(Type.FLOAT, false, false);
            case "bool":
                return new FullType(Type.BOOL, false, false);
            case "char":
                return new FullType(Type.CHAR, false, false);
            case "string":
                return new FullType(Type.STRING, false, false);
            default:
                throw new LangException("Error: unknown literal type");
        }
    }
}