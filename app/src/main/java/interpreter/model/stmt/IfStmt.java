package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.IDictionary;
import interpreter.model.adt.IHeap;
import interpreter.model.adt.IStack;
import interpreter.model.exp.IExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;

import java.util.Optional;

public record IfStmt(IExp cond, IStmt thenS, IStmt elseS) implements  IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        IDictionary<String, IValue> symTable = state.getSymTable();
        IStack<IStmt> exeStack = state.getExeStack();
        IHeap heap = state.getHeap();
        IValue c = cond.eval(symTable,heap);
        if (!(c instanceof BoolValue(boolean isTrue))) throw new StatementException("condition in if statement is not boolean");
        if(isTrue) exeStack.push(thenS);
        else exeStack.push(elseS);
        return Optional.empty();
    }
    @Override public String toString() { return "if "+cond.toString()+" then "+thenS.toString()+" else "+elseS.toString(); }
}
