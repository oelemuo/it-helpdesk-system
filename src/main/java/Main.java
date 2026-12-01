import jdk.jshell.StatementSnippet;
import org.w3c.dom.ls.LSOutput;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;


public class Main {

    private static int nextId = 4;
    public static void main(String[] args){
        TicketRepository repository = new InMemoryTicketRepository();

        TicketService ticketService = new TicketService(repository);
        Scanner scanner = new Scanner(System.in);

        /**Ticket ticket1 = new Ticket(
                1,
                "Networking Issue",
                "Unable to connect to the network",
                Priority.HIGH
        );

        Ticket ticket2 = new Ticket(
                2,
                "Password Reset",
                "User forgot their password",
                Priority.HIGH
        );

        Ticket ticket3 = new Ticket(
                3,
                "Networking Issue",
                "VPN tunnel unable to connect",
                Priority.HIGH
        );

        ArrayList<Ticket> tickets = new ArrayList<>();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        **/
        boolean running = true;

        while(running){
            System.out.println("\nIT HelpDesk System");
            System.out.println("1. Create Ticket");
            System.out.println("2. View All Tickets");
            System.out.println("3. Update Ticket");
            System.out.println("4. Delete Ticket");
            System.out.println("5. Exit");

            System.out.print("Enter your choice");
            String choice = scanner.nextLine();

            switch(choice){

                case "1":
                    System.out.println("Creating Ticket...");
                    createTicket(scanner, ticketService);
                    break;
                case "2":
                    System.out.println("Displaying Tickets...");
                    viewTickets(ticketService);
                    break;


                case "3":
                    updateTicket(scanner, ticketService);
                    break;

                case "4":
                    deleteTicket(scanner, ticketService);
                    break;

                case "5":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        }

    }

    public static void createTicket(Scanner scanner, TicketService ticketService) {
        System.out.println("Enter a ticket title: ");
        String title = scanner.nextLine();

        System.out.println("Enter ticket description: ");
        String description = scanner.nextLine();

        System.out.println("Enter ticket priority:");

        try{
            Priority priority = Priority.valueOf(
                    scanner.nextLine().trim().toUpperCase()
            );

            Ticket ticket = ticketService.createTicket(
                    title, description, priority
            );

            System.out.println("Ticket successfully created!");
            System.out.println("Ticket ID: " + ticket.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid priority");
        }
    }

    /**public static void createTicket(Scanner scanner, ArrayList<Ticket> tickets){
        System.out.print("Please enter a title:");
        String title = scanner.nextLine();

        System.out.print("Please enter a ticket description:");
        String description = scanner.nextLine();

        System.out.print("Please enter a ticket priority:");
        Priority priority;
        try{
            priority = Priority.valueOf(
                    scanner.nextLine().trim().toUpperCase()
            );
        }catch (IllegalArgumentException e) {
            System.out.println("Invalid Priority");
            return;
        }

        int id = nextId++;

        Ticket newTicket = new Ticket(id, title, description, priority);
        tickets.add(newTicket);

        System.out.println("Ticket Successfully created!");
    }
    */
    public static void viewTickets(TicketService ticketService)  {
        for (Ticket ticket : ticketService.getAllTickets()) { // requesting tickets from the ticketService class
            System.out.println("ID: " + ticket.getId());
            System.out.println("Title: " + ticket.getTitle());
            System.out.println("Description:  " + ticket.getDescription());
            System.out.println("Priority: " + ticket.getPriority());
            System.out.println("Status: " + ticket.getStatus());
            System.out.println("----------------------");
        }
    }

    public static void updateTicket(Scanner scanner,
                                    TicketService ticketService) {
        try {
            System.out.print("Enter ticket ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter new status: ");
            Status status = Status.valueOf(
                    scanner.nextLine().trim().toUpperCase().replace(" ", "_")
            );

            System.out.print("Enter new priority: ");
            Priority priority = Priority.valueOf(
                    scanner.nextLine().trim().toUpperCase()
            );

            boolean updated = ticketService.updateTicket(id, status, priority);

            if (updated) {
                System.out.println("Ticket successfully updated!");
            } else {
                System.out.println("Ticket not found.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid ID, status or priority.");
        }
    }

    public static void deleteTicket(Scanner scanner,
                                    TicketService ticketService) {
        try {
            System.out.print("Enter ticket ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            boolean deleted = ticketService.deleteTicket(id);

            if (deleted) {
                System.out.println("Ticket successfully deleted!");
            } else {
                System.out.println("Ticket not found.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        }
    }
}