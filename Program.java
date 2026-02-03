public class Program extends Token {
    private ClassDecl classDecl;
    
    public Program(ClassDecl classDecl) {
        this.classDecl = classDecl;
    }
    
    @Override
    public String toString(int t) {
        return classDecl.toString(t);
    }
    
    public String typeCheck() throws LangException {
        symbolTable = new SymbolTable();
        return classDecl.typeCheck();
    }
}