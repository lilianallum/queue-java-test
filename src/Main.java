import java.util.Scanner;

public class Main {

    boolean isAnItem;

    public static void main(String[] args) {
        String[] queue = new String[4];
        int frontPointer = 1;
        int rearPointer = 1;
        String choice = "Y";
        Scanner scan = new Scanner(System.in);
        while (choice.equals("Y")) {
            System.out.println("Add or Remove from queue");
            String answer = scan.nextLine();
            if (answer.equals("Add")) {
                System.out.println(rearPointer);
                queue = addToQueue(queue, frontPointer, rearPointer);
                rearPointer++;
                if (rearPointer == queue.length) {
                    rearPointer = 0;
                } else if (rearPointer == frontPointer) {
                    rearPointer--;
                }
            } else if (answer.equals("Remove")) {
                System.out.println(frontPointer);
                queue = removeFromQueue(queue, frontPointer, rearPointer);
                if (frontPointer == queue.length) {
                    frontPointer = 0;
                } else if (frontPointer != rearPointer) {
                    frontPointer++;
                }
            }
            System.out.println("Would you like to go again Y/N");
            choice = scan.nextLine();
        }
    }

    static String[] addToQueue(String[] queue, int frontPointer, int rearPointer) {
        Scanner scan = new Scanner(System.in);
        if (queue[rearPointer]  == null) {
            System.out.println("What would you like to add to the queue?");
            String add = scan.nextLine();
            queue[rearPointer] = add;
        } else {
            System.out.println("Queue is full.");
        }
        return queue;
    }

    static String[] removeFromQueue(String[] queue, int frontPointer, int rearPointer) {
        if (frontPointer != rearPointer) {
            String remove = queue[frontPointer];
            System.out.println(remove);
        } else {
            System.out.println("Queue is empty");
        }
        return queue;
    }
}

