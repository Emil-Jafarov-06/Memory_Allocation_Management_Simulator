public class MemoryBlock {

    private Integer start; // Start point of the memory block
    private Integer end; // End point of the memory block
    private Integer size; // Size of the memory block (256 MB when started)
    private String processName; // The name of the process assigned to this memory block (FREE when memory is free)
    private MemoryBlock next; // Next memory block
    private MemoryBlock prev; // Previous memory block

    public MemoryBlock(Integer start, Integer size, String processName) {
        this.start = start;
        this.end = start + size;
        this.size = size;
        this.processName  = processName;
        this.next = null;
        this.prev = null;
    }

    public boolean isBlockFree(){
        return processName.equals("FREE");
    }

    @Override
    public String toString() {
        return String.format("[%d MB – %d MB)  %d MB  → %s",
                start, end, size, processName);
    }

    public Integer getStart() {
        return start;
    }

    public Integer getEnd() {
        return end;
    }

    public Integer getSize() {
        return size;
    }

    public String getProcessName() {
        return processName;
    }

    public MemoryBlock getNext() {
        return next;
    }

    public MemoryBlock getPrev() {
        return prev;
    }

    public void setNext(MemoryBlock next) {
        this.next = next;
    }

    public void setPrev(MemoryBlock prev) {
        this.prev = prev;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public void setSize(Integer size) {
        this.size = size;
        this.end = this.start + this.size;
    }
}
