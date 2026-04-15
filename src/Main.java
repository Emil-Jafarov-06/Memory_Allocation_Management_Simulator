import java.util.ArrayList;
import java.util.List;

public class Main {

    public static Integer memorySize = 256; // MB

    public static void main(String[] args) {
        // Array containing all 4 types of algorithms
        String[] algorithms = new String[]{"First Fit", "Next Fit", "Best Fit", "Worst Fit"};
        List<Command> commands = fillWithWorks();

        for(String alg : algorithms){
            MemoryManager manager = new MemoryManager(memorySize); // Creates a MemoryManager object for each algorithms

            printHeader(alg); // Logs header
            Integer stepNumber = 0;
            for (Command cmd : commands) {
                stepNumber++;
                boolean success = false;

                // Allocation commands
                if(cmd.getType() == ProcessType.ALLOCATE){
                    // Depending on the algorithm, calls the respective method
                    if(alg.equals(algorithms[0]))
                        success = manager.firstFit(cmd.getProcessName(), cmd.getSize());
                    else if(alg.equals(algorithms[1]))
                        success = manager.nextFit(cmd.getProcessName(), cmd.getSize());
                    else if(alg.equals(algorithms[2]))
                        success = manager.bestFit(cmd.getProcessName(), cmd.getSize());
                    else if(alg.equals(algorithms[3]))
                        success = manager.worstFit(cmd.getProcessName(), cmd.getSize());
                } else{ // Deallocation commands
                    success = manager.deallocate(cmd.getProcessName(), alg);
                }

                printLogEntry(stepNumber, cmd, success); // logs the status after each command
                manager.seeMemory(); // Logs the representation of memory
            }

            printSummary(manager, alg); // Logs the summary of memory changes by the algorithm
        }
    }




    private static void printHeader(String algorithm){
        StringBuilder sb = new StringBuilder("\n");
        sb.append("=".repeat(50)).append("\n").append(String.format(" Memory Size: %d MegaBytes || Algorithm: %s", memorySize, algorithm))
                .append("\n").append("=".repeat(50)).append("\n");
        System.out.println(sb);
    }

    private static void printLogEntry(Integer stepNumber, Command cmd, boolean success) {
        System.out.printf("Step %d || Status: %s || %s\n", stepNumber, success ? "Success" : "Failure", cmd);
    }

    private static void printSummary(MemoryManager manager, String alg) {
        StringBuilder sb = new StringBuilder();
        sb.append("<--->".repeat(10));
        sb.append("\nSUMMARY:\n");
        sb.append("Algorithm: ").append(alg);
        sb.append("\nCurrent Memory Usage: ").append(manager.getMemoryInUse());
        sb.append("\nPeak Memory Usage: ").append(manager.getPeakMemoryUsage());
        sb.append("\nNumber of Successful Allocations: ").append(manager.getSuccessfulAllocations());
        sb.append("\nNumber of Failed Allocations: ").append(manager.getFailedAllocations());
        sb.append("\nNumber of Successful Deallocations: ").append(manager.getSuccessfulDeallocations());
        sb.append("\nCurrent Number of Holes (Free Memory Spaces): ").append(manager.getNumOfHoles());
        sb.append("\nPeak Number of Holes: ").append(manager.getPeakNumOfHoles()).append("\n");
        sb.append("<--->".repeat(10));
        System.out.println(sb);
    }

    // Creates a list of commands to work with
    private static List<Command> fillWithWorks() {
        List<Command> commands = new ArrayList<>();

        commands.add(new Command("Process A", ProcessType.ALLOCATE, 40));
        commands.add(new Command("Process B", ProcessType.ALLOCATE, 18));
        commands.add(new Command("Process C", ProcessType.ALLOCATE, 32));
        commands.add(new Command("Process D", ProcessType.ALLOCATE, 12));
        commands.add(new Command("Process E", ProcessType.ALLOCATE, 28));
        commands.add(new Command("Process F", ProcessType.ALLOCATE, 50));
        commands.add(new Command("Process G", ProcessType.ALLOCATE, 26));

        commands.add(new Command("Process B", ProcessType.DEALLOCATE, null));
        commands.add(new Command("Process D", ProcessType.DEALLOCATE, null));
        commands.add(new Command("Process F", ProcessType.DEALLOCATE, null));

        commands.add(new Command("Process H", ProcessType.ALLOCATE, 10));
        commands.add(new Command("Process I", ProcessType.ALLOCATE, 17));
        commands.add(new Command("Process J", ProcessType.ALLOCATE, 11));

        commands.add(new Command("Process E", ProcessType.DEALLOCATE, null));
        commands.add(new Command("Process A", ProcessType.DEALLOCATE, null));

        commands.add(new Command("Process K", ProcessType.ALLOCATE, 24));
        commands.add(new Command("Process L", ProcessType.ALLOCATE, 16));
        commands.add(new Command("Process M", ProcessType.ALLOCATE, 20));
        commands.add(new Command("Process N", ProcessType.ALLOCATE, 14));

        commands.add(new Command("Process O", ProcessType.ALLOCATE, 30));
        commands.add(new Command("Process P", ProcessType.ALLOCATE, 22));

        return commands;
    }
}