enum Type {
    INT, FLOAT, CHAR, STRING, BOOL, VOID
}

class FullType {
    private Type type;
    private boolean isArray;
    private boolean isFinal;
    
    public FullType(Type type, boolean isArray, boolean isFinal) {
        this.type = type;
        this.isArray = isArray;
        this.isFinal = isFinal;
    }
    
    public Type getType() {
        return type;
    }
    
    public boolean isArray() {
        return isArray;
    }
    
    public boolean isFinal() {
        return isFinal;
    }
    
    public static Type stringToType(String s) {
        switch(s.toLowerCase()) {
            case "int": return Type.INT;
            case "float": return Type.FLOAT;
            case "char": return Type.CHAR;
            case "string": return Type.STRING;
            case "bool": return Type.BOOL;
            case "void": return Type.VOID;
            default: throw new RuntimeException("Unknown type: " + s);
        }
    }
    
    public boolean equals(FullType other) {
        return this.type == other.type 
            && this.isArray == other.isArray 
            && this.isFinal == other.isFinal;
    }
}
