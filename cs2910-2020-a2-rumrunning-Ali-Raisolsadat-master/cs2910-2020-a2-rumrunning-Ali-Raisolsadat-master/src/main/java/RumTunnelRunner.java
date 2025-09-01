import java.util.ArrayList;
import java.util.Scanner;

/**
 * This is a very simple RumInventory driver. Initially the user will be asked for the number of commands, and then
 * the commands themselves.
 */
public class RumTunnelRunner {
    static RumInventoryTunnel rumInventoryTunnel = new RumInventoryTunnel();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of barrels are you going to add or remove: ");//enter the number of input lines
        int numCommands = Integer.parseInt(input.nextLine());

        ArrayList<String> commands = new ArrayList<>();

        System.out.println("Commands to add or remove barrels (press ENTER key for next command): ");
        while (numCommands > 0 && input.hasNext()) {
            String line = input.nextLine();
            commands.add(line);
            numCommands--;
        }

        for (String cmd : commands) {
            if (cmd.contains("remove")) {
                System.out.println(handleRemove(cmd));
            } else if (cmd.contains("add")) {
                handleAdd(cmd);
            } else {
                System.out.println("Your command is wrong. Try again!");
            }
        }

    }

    /**
     * Method to handle the add commands
     * @param command is the add command from the user input
     */
    public static void handleAdd(String command) {
        Scanner lineReader = new Scanner(command);
            lineReader.useDelimiter(" ");

            String add, aOrBorC, liters;
            add = lineReader.next();
            aOrBorC = lineReader.next();
            liters = lineReader.next();

            if (aOrBorC.contains("A")) {
                rumInventoryTunnel.addA(Integer.parseInt(liters));
            }
            if (aOrBorC.contains("B")) {
                rumInventoryTunnel.addB(Integer.parseInt(liters));
            }
            if (aOrBorC.contains("C")){
                rumInventoryTunnel.addC(Integer.parseInt(liters));
            }
    }

    /**
     * Method to handle the remove commands
     * @param command is the remove command from the user input
     */
    public static int handleRemove(String command) {
        Scanner lineReader = new Scanner(command);
        lineReader.useDelimiter(" ");
        int amtOfRum = 0;

        String remove, aOrBorC;
        remove = lineReader.next();
        aOrBorC = lineReader.next();

        if (aOrBorC.contains("A")) {
            amtOfRum = rumInventoryTunnel.removeA();
        }
        if (aOrBorC.contains("B")) {
            amtOfRum = rumInventoryTunnel.removeB();
        }
        if (aOrBorC.contains("C")){
            amtOfRum = rumInventoryTunnel.removeC();
        }

        return amtOfRum;
    }
}
