import java.util.*;

class SymbolTable
{
    ArrayList<ArrayList<Pair<String, FullType>>> table;
    
    public SymbolTable()
    {
        table = new ArrayList<ArrayList<Pair<String, FullType>>>();
        table.add(new ArrayList<Pair<String, FullType>>());
    }
    
    public void startScope()
    {
        table.add(new ArrayList<Pair<String, FullType>>());
    }
    
    public void endScope()
    {
        table.remove(table.size()-1);
    }
    
    public void addVar(String id, FullType type) throws LangException
    {
        for (Pair<String, FullType> p : table.get(table.size()-1))
        {
            if (p.getKey().equals(id))
                throw new LangException("Error: " + id + " is already declared");
        }
        table.get(table.size()-1).add(new Pair<String, FullType>(id, type));
    }
    
    public void addMethod(String id, FullType signature) throws LangException
    {
        for (Pair<String, FullType> p : table.get(table.size()-1))
        {
            if (p.getKey().equals(id))
                throw new LangException("Error: method '" + id + "' is already declared");
        }
        table.get(table.size()-1).add(new Pair<String, FullType>(id, signature));
    }
    
    public FullType get(String id) throws LangException
    {
        for (int i = table.size()-1; i >= 0; i--)
        {
            for (Pair<String, FullType> p : table.get(i))
            {
                if (p.getKey().equals(id))
                    return p.getValue();
            }
        }
        throw new LangException("Error: " + id + " not ");
    }
}