**Memory Allocation and Management Simulator**



This project is written in Java. It includes four different ways to allocate memory, which are First Fit, Next Fit, Best Fit, and Worst Fit, in a memory space of 256 MB. The user can see how each way of allocating memory uses the memory, handles problems with memory, and deals with removing memory that is no longer needed.



**Design:**



When you run the program, the Main.java file creates a list of de/allocation commands. It runs these commands on each of the four ways of allocating memory separately. For each algorithm, a new instance of MemoryManager is created. At first, there is a single free block of 256 MB. As the program runs, it allocates memory for processes, splits it into blocks, deallocates processes, and merges neighboring free blocks.



**Memory Management Mechanism:**



Memory management is handled by the MemoryManager.java file. Each memory block has a starting and ending point, size, pointers to neighboring processes, and the name of the process allocated to it (FREE if there is no allocation). Allocation of processes occurs according to the algorithm; when a process is removed from memory, the block of memory becomes free again and merges with free memory spaces next to it if there are any.



**Critical Operations:**



The program has to be able to split a block of memory into smaller blocks and combine blocks of free memory that are next to each other when memory is removed. These operations are very important because they have to be done so that the program can keep track of all the blocks of memory and make sure that the memory is used efficiently. The program also has to update the Next Fit pointer when using the Next Fit algorithm, which is used to keep track of the block of memory to be used for the next allocation.



**Logging:**



For each command, the program prints out the stage number, whether the command was successful or not, and the view of memory's current state. Also, for us to be able to see the difference between allocations, at the end of each algorithm, the program produces a summary of successful and failed allocations, successful deallocations, peak memory used, current memory usage, peak number of holes, and current number of holes.



**Performances:**



The user can see and compare the results by creating different command sequences. Overall, the best fit is the one that uses the memory most efficiently. Next Fit and First Fit algorithms show similar results. Worst Fit is the most inefficient one by creating the most holes in the memory.

