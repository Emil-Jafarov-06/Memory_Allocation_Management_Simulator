public class MemoryManager {

    private Integer totalSize; // Total Memory size (256 Mb for this assignment)
    private MemoryBlock head; // Head of the linkedlist
    private MemoryBlock nextPoint; // Points to the last allocated memory block (used for Next Fit Algorithm)

    // All useful information for summary
    private Integer peakNumOfHoles = 0;
    private Integer numOfHoles = 0;
    private Integer successfulAllocations = 0;
    private Integer successfulDeallocations = 0;
    private Integer failedAllocations = 0;
    private Integer memoryInUse = 0;
    private Integer peakMemoryUsage = 0;

    public MemoryManager(Integer totalSize){
        this.totalSize = totalSize;
        this.head = new MemoryBlock(0, totalSize, "FREE");
        this.nextPoint = head;
    }

    // This algorithm finds the first free memory block that the process can fit into
    public boolean firstFit(String processName, int size) {
        MemoryBlock current = head;

        while(current != null){
            if(current.isBlockFree() && current.getSize() >= size){
                // Allocating the process in the memory
                allocateBlock(current, processName, size);
                // Setting useful summary info
                successfulAllocations++;
                setMemoryUsed();
                setHoleCounts();
                return true;
            }
            current = current.getNext();
        }
        // If no free memory block is found, the allocation fails
        failedAllocations++;
        return false;
    }

    // This algorithm finds the first free memory block after the last allocated memory block (nextPoint)
    public boolean nextFit(String processName, int size) {
        MemoryBlock start = nextPoint; // defines the start block of the search
        MemoryBlock current = nextPoint; // stores currently checked block

        // Checks from the nextPoint till the end of the memory
        while(current != null){
            if(current.isBlockFree() && current.getSize() >= size){
                // Allocating the process in the memory
                allocateBlock(current, processName, size);
                // Storing the nextPoint
                if(current.getNext() != null) nextPoint = current.getNext();
                else nextPoint = head;
                // Setting useful summary info
                successfulAllocations++;
                setMemoryUsed();
                setHoleCounts();
                return true;
            }
            current = current.getNext();
        }

        // If no available memory block was found in the first loop, it returns back to head block and searches till the start
        current = head;
        while(current != null && current != start){
            if(current.isBlockFree() && current.getSize() >= size){
                // Allocating the process in the memory
                allocateBlock(current, processName, size);
                // Storing the nextPoint
                if(current.getNext() != null) nextPoint = current.getNext();
                else nextPoint = head;
                // Setting useful summary info
                successfulAllocations++;
                setMemoryUsed();
                setHoleCounts();
                return true;
            }
            current = current.getNext();
        }
        // If no free memory block is found, the allocation fails
        failedAllocations++;
        return false;
    }

    // This algorithm finds the smallest memory block the process can fit into
    public boolean bestFit(String processName, int size) {
        MemoryBlock bestBlock = null;
        MemoryBlock current = head;

        // Iterates through the whole linked list to find the block
        while(current != null){
            if(current.isBlockFree() && current.getSize() >= size){
                if(bestBlock == null || current.getSize() < bestBlock.getSize()){
                    bestBlock = current;
                }
            }
            current = current.getNext();
        }

        if(bestBlock != null){
            // Allocating the process in the memory
            allocateBlock(bestBlock, processName, size);
            // Setting useful summary info
            successfulAllocations++;
            setMemoryUsed();
            setHoleCounts();
            return true;
        }
        // If no free memory block is found, the allocation fails
        failedAllocations++;
        return false;
    }

    // This algorithm finds the biggest memory block the process can fit into
    public boolean worstFit(String processName, int size) {
        MemoryBlock worstBlock = null;
        MemoryBlock current = head;

        // Iterates through the whole linked list to find the block
        while(current != null){
            if(current.isBlockFree() && current.getSize() >= size){
                if(worstBlock == null || current.getSize() > worstBlock.getSize()){
                    worstBlock = current;
                }
            }
            current = current.getNext();
        }

        if(worstBlock != null) {
            // Allocating the process in the memory
            allocateBlock(worstBlock, processName, size);
            // Setting useful summary info
            successfulAllocations++;
            setMemoryUsed();
            setHoleCounts();
            return true;
        }
        // If no free memory block is found, the allocation fails
        failedAllocations++;
        return false;
    }

    // This function is called to allocate a memory block for the process
    private void allocateBlock(MemoryBlock freeBlock, String processName, int size) {
        // If the free block has a larger memory space, it takes the block having the same size as process
        // And, creates remainder block
        if(freeBlock.getSize() > size){
            MemoryBlock remainderBlock =
                    new MemoryBlock(freeBlock.getStart() + size,
                            freeBlock.getSize()-size, "FREE");

            // Sets the consistency of the linked list structure
            remainderBlock.setNext(freeBlock.getNext());
            remainderBlock.setPrev(freeBlock);
            freeBlock.setNext(remainderBlock);
            if(remainderBlock.getNext() != null) remainderBlock.getNext().setPrev(remainderBlock);
        }

        // Sets the block features
        freeBlock.setSize(size);
        freeBlock.setProcessName(processName);
    }

    // This function searches the linked list starting from head to find the block and deallocates it
    public boolean deallocate(String processName, String alg) {
        MemoryBlock mb = head;
        while(mb != null){
            if(mb.getProcessName().equals(processName)){
                // If found, the block becomes free again
                mb.setProcessName("FREE");
                // If the next block is also free, the block gets merged with it.
                if(mb.getNext() != null && mb.getNext().isBlockFree()){
                    mergeWithNext(mb);
                }
                // If the previous block is also free, the block gets merged with it.
                if(mb.getPrev() != null && mb.getPrev().isBlockFree()){
                    mergeWithNext(mb.getPrev());
                }
                // Useful for Next Fit algorithm | when nextPoint is deallocated
                if (alg.equals("Next Fit") && (nextPoint == null || !isInList(nextPoint))) {
                    nextPoint = head;
                }
                // Setting useful summary info
                successfulDeallocations++;
                setMemoryUsed();
                setHoleCounts();
                return true;
            }
            mb = mb.getNext();
        }
        return false;
    }

    // This function returns true if memory block exists in the linked list
    private boolean isInList(MemoryBlock target) {
        MemoryBlock current = head;
        while (current != null) {
            if (current == target) return true;
            current = current.getNext();
        }
        return false;
    }

    // This method merges two free blocks
    private void mergeWithNext(MemoryBlock block) {
        MemoryBlock next = block.getNext();
        block.setSize(block.getSize()+ next.getSize());
        block.setNext(next.getNext());
        if(block.getNext()!=null){
            block.getNext().setPrev(block);
        }
        if(nextPoint == next){
            if(block.getNext() != null) nextPoint = block.getNext();
            else nextPoint = head;
        }
    }

    // Prints out the memory state
    public void seeMemory() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%d Megabytes Memory:\n", totalSize));
        sb.append("-".repeat(50)).append("\n");
        MemoryBlock current = head;
        for(int block = 1; current!=null; current = current.getNext(), block++){
            sb.append("Block ").append(block).append(" | ").append(current).append("\n");
        }
        sb.append("-".repeat(50)).append("\n");
        System.out.println(sb);
    }

    // Sets current and peak memory usage
    private void setMemoryUsed() {
        MemoryBlock current = head;
        Integer memoryInUse = 0;
        while(current!=null){
            if(!current.isBlockFree()) memoryInUse += current.getSize();
            current = current.getNext();
        }
        this.memoryInUse = memoryInUse;
        this.peakMemoryUsage = Integer.max(this.peakMemoryUsage, memoryInUse);
    }

    // Sets current and peak hole counts
    private void setHoleCounts() {
        MemoryBlock current = head;
        Integer numOfHoles = 0;
        while(current!=null){
            if(current.isBlockFree()) numOfHoles++;
            current = current.getNext();
        }
        this.numOfHoles = numOfHoles;
        this.peakNumOfHoles = Integer.max(this.peakNumOfHoles, numOfHoles);
    }

    public Integer getPeakNumOfHoles() {
        return peakNumOfHoles;
    }

    public Integer getNumOfHoles() {
        return numOfHoles;
    }

    public Integer getSuccessfulAllocations() {
        return successfulAllocations;
    }

    public Integer getSuccessfulDeallocations() {
        return successfulDeallocations;
    }

    public Integer getMemoryInUse() {
        return memoryInUse;
    }

    public Integer getFailedAllocations() {
        return failedAllocations;
    }

    public Integer getPeakMemoryUsage() {
        return peakMemoryUsage;
    }
}
