package interpreter.model.stmt;

import interpreter.exceptions.ADTException;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ForkStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp() throws ADTException {
        state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyDictionary<>(), new MyHeap(), new NopStmt());
        state.getExeStack().pop();
    }

    @Test
    void childGetsNewIdAndSymTableCopy() throws MyException {
        PrgState child = new ForkStmt(new NopStmt()).execute(state).orElseThrow();
        assertNotEquals(state.getId(), child.getId());
        assertNotSame(state.getSymTable(), child.getSymTable());
    }

    @Test
    void heapFileTableAndOutRemainTheSame() throws MyException {
        PrgState child = new ForkStmt(new NopStmt()).execute(state).orElseThrow();
        assertSame(state.getHeap(), child.getHeap());
        assertSame(state.getFileTable(), child.getFileTable());
        assertSame(state.getOut(), child.getOut());
    }

    @Test
    void parentDoesntSeeChangeOfVariableInChild() throws MyException {
        new VarDeclStmt(new IntType(), "v").execute(state);
        new AssignStmt("v", new ValueExp(new IntValue(1))).execute(state);
        PrgState child = new ForkStmt(new AssignStmt("v", new ValueExp(new IntValue(2))))
                .execute(state).orElseThrow();
        child.oneStep();
        assertEquals(new IntValue(1), state.getSymTable().lookup("v"));
        assertEquals(new IntValue(2), child.getSymTable().lookup("v"));
    }
}
