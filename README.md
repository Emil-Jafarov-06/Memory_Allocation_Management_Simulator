Assignment: Memory Allocation and Management Simulator



Name: Emil Jafarov (20416)



Course: Operating Systems



Instructor: Umid Suleymanov



Objective:

This assignment is to build and simulate a contiguous memory manager algorithm, displaying how the operating system allocates memory when a process is created, deallocates memory when a process is removed, and manages fragmentation.



Overview:

This program simulates a physical 256 MB memory space using a doubly linked list. Each node of the linked list will either represent an allocated process block or a free hole (located in memory). The simulator has to create a predefined workload of allocation and deallocation commands for the operating system (approaches) and apply one of the following strategies to allocate memory to processes:

\- First Fit

\- Next Fit

\- Best Fit

\- Worst Fit



When a process is removed from memory, the process's memory will be marked as available in memory and merged with adjacent free available space (this will reduce fragmentation).



Program Files

\- Main.java - Entry point for this program; runs all allocations/deallocations; tests all algorithms using the previously defined workload.

\- MemoryManager.java - Manages memory; presents allocation strategy; stores all deallocation information; maintains and summarizes memory statistics.

\- MemoryBlock.java - Creates the structure used for memory blocks; represents an allocated memory block or free memory block.

\- Command.java - Creates the structure used for building the allocation/deallocation command; prevents accidental overlapping of command ID values.

\- ProcessType.java - Defines the two types of commands: ALLOCATE, DEALLOCATE.



How to Run:



1\. Open the terminal in the project folder.

2\. Compile all the Java files:

&#x20; javac \*.java

3\. Run the program:

&#x20; java Main



Program Behavior:



\- Starting from an empty memory block of 256 MB, the simulator runs the same workload independently across all four allocation algorithms.

\- Upon completion of each command, the program outputs:

&#x20; - Current command number

&#x20; - Success/failure status of command execution

&#x20; - Memory current state

\- At the end of each algorithm, the program produces a summary

&#x20; - successful allocations

&#x20; - failed allocations

&#x20; - successful deallocations

&#x20; - peak memory used

&#x20; - current memory usage

&#x20; - peak number of holes

&#x20; - current number of holes

