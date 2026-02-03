JAVA=java
JAVAC=javac
JFLEX=$(JAVA) -jar tools/jflex-full-1.8.2.jar
CUPJAR=tools/java-cup-11b.jar
CUP=$(JAVA) -jar $(CUPJAR)
CP=.;$(CUPJAR)

AST_FILES= Token.java Pair.java Program.java StmtList.java \
    Stmt.java AssignStmt.java IfStmt.java WhileStmt.java \
    ReadStmt.java PrintStmt.java PrintLineStmt.java CallStmt.java \
    ReturnStmt.java IncrementStmt.java DecrementStmt.java BlockStmt.java \
    Expr.java Name.java IdName.java ArrayName.java \
    OperandExpr.java BinExpr.java UnaryExpr.java \
    TernaryExpr.java CastExpr.java CallExpr.java \
    ArgList.java NameList.java ExprList.java \
    ClassDecl.java MemberDecls.java FieldDecl.java ArrayFieldDecl.java \
    MethodDecl.java ArgDecl.java ArgDeclList.java \
    FieldDeclList.java MethodDeclList.java LangException.java \
    FullType.java SymbolTable.java

.SUFFIXES: $(SUFFIXES) .class .java
.java.class:
	$(JAVAC) -cp $(CP) $*.java

default: run

all: Lexer.java parser.java sym.java compile-ast compile-generated compile-scanner compile-typechecker

Lexer.java: tokens.jflex
	$(JFLEX) tokens.jflex

parser.java sym.java: grammar.cup
	$(CUP) -interface -expect 1 < grammar.cup

compile-ast: $(AST_FILES)
	$(JAVAC) -cp $(CP) $(AST_FILES)

compile-generated: parser.java Lexer.java sym.java
	$(JAVAC) -cp $(CP) sym.java
	$(JAVAC) -cp $(CP) Lexer.java
	$(JAVAC) -cp $(CP) parser.java

compile-scanner: ScannerTest.java
	$(JAVAC) -cp $(CP) ScannerTest.java

compile-typechecker: TypeCheckingTest.java
	$(JAVAC) -cp $(CP) TypeCheckingTest.java

parserD.java: grammar.cup
	$(CUP) -interface -dump < grammar.cup

# tests
run: all
	$(JAVA) -cp $(CP) TypeCheckingTest emptyclasstest.txt
	$(JAVA) -cp $(CP) TypeCheckingTest example_input.txt

clean:
	del /Q *.class 2>nul
	del /Q Lexer.java parser.java sym.java 2>nul
	del /Q *-output.txt 2>nul