public class Command {

    private ProcessType type; // ALLOCATION or DEALLOCATION
    private String processName; // The name of the process
    private Integer size; // Size of the process it will capture in the memory

    public Command(String processName, ProcessType type, Integer size){
        this.processName = processName;
        this.type = type;
        if(type==ProcessType.ALLOCATE) this.size = size;
    }

    public String toString(){
        if(this.type==ProcessType.ALLOCATE) return String.format("Allocated %d Mb for %s.", this.size, this.processName);
        return String.format("Deallocated %s", this.processName);
    }

    public ProcessType getType() {
        return type;
    }

    public String getProcessName() {
        return processName;
    }

    public Integer getSize() {
        return size;
    }
}
