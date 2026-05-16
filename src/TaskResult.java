import java.io.Serializable;

public class TaskResult implements Serializable {

    private Object result;
    private long executionTimeNano;

    public TaskResult(Object result, long executionTimeNano) {
        this.result = result;
        this.executionTimeNano = executionTimeNano;
    }

    public Object getResult() {
        return result;
    }

    public long getExecutionTimeNano() {
        return executionTimeNano;
    }

    public double getExecutionTimeMillis() {
        return executionTimeNano / 1_000_000.0;
    }
}