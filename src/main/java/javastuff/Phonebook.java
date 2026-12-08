package javastuff;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Phonebook {
    // these are constants
    static final int MAX_NUMBER_OF_CONTACTS=100;
    static final String FILENAME="contacts.txt";

    // these are real members
    Contact[] contacts;
    int capacity;

    public Phonebook() {
        this.contacts=new Contact[MAX_NUMBER_OF_CONTACTS];
        this.capacity=0;
    }

    public void read() {
        File file = new File(FILENAME);
        Scanner scanner = null;
        try {
            scanner = new Scanner(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        int lineCounter = 0;
        while (scanner.hasNextLine()) {
            String currentLine = scanner.nextLine();
            lineCounter++;
            String[] splitStrings = currentLine.split(",");
            if (splitStrings.length != 3) {
                System.err.println("You stupid user! Your line " + lineCounter + " is very bad");
                return;
            }
            Contact newContact = new Contact(splitStrings[0], splitStrings[1], splitStrings[2]);
            contacts[capacity] = newContact;
            capacity++;
        }
    }

    public void write() {
        try {
            FileWriter fileWriter = new FileWriter(FILENAME);
            for (int i = 0; i < capacity; i++) {
                Contact currentContact = this.contacts[i];
                String contactToWrite=String.format("%s,%s,%s\n",
                        currentContact.getName(),
                        currentContact.getSurname(),
                        currentContact.getPhone());
                fileWriter.write(contactToWrite);
            }
            fileWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void print() {
        for (int i = 0; i < capacity; i++) {
            System.out.println(contacts[i]);
        }
    }

    public void loopMenu() {
        outer: while(true) {
            System.out.println("Phonebook in java (ver 5.6.1-beta)");
            System.out.println("==================================");
            System.out.println("1) add contact");
            System.out.println("2) remove contact");
            System.out.println("3) search for contact");
            System.out.println("4) change contact phone");
            System.out.println("5) print the phonebook");
            System.out.println("6) exit");
            Scanner scanner=new Scanner(System.in);
            String userAnswer=scanner.nextLine();
            switch (userAnswer) {
                case "1":
                    this.addContact(scanner);
                    break;
                case "2":
                    this.removeContact(scanner);
                    break;
                case "3":
                    this.searchForContact(scanner);
                    break;
                case "4":
                    this.changePhone(scanner);
                    break;
                case "5":
                    this.print();
                    break;
                case "6":
                    this.write();
                    break outer;
                default:
                    System.out.println("I don't know what you mean");
                    break;
            }
        }
    }

    private void addContact(Scanner scanner) {
        System.out.print("What is the name of the contact: ");
        String name=scanner.nextLine();
        System.out.print("What is the surname of the contact: ");
        String surname=scanner.nextLine();
        System.out.print("What is the phone of the contact: ");
        String phone=scanner.nextLine();
        Contact newContact = new Contact(name, surname, phone);
        this.contacts[capacity]=newContact;
        capacity++;
    }

    private void removeContact(Scanner scanner) {
        /*
            contacts:
                | X | Y | Z | NULL | NULL | NULL |....
            We search for Y to remove it
                | X | Z | NULL | NULL | NULL | NULL |....
                capacity = 2
         */
        System.out.print("What is the name of the contact: ");
        String name=scanner.nextLine();
        for(int i=0;i<this.capacity;i++) {
            Contact currentContact=this.contacts[i];
            if(currentContact.getName().equals(name)) {
                if(i<this.capacity-1) {
                    this.contacts[i] = this.contacts[capacity - 1];
                }
                this.contacts[capacity-1]=null;
                this.capacity--;
                return;
            }
        }
        System.out.println("Haven't found you contact");
    }

    private void searchForContact(Scanner scanner) {
        System.out.print("What is the name of the contact: ");
        String name=scanner.nextLine();
        for(int i=0;i<this.capacity;i++) {
            Contact currentContact = this.contacts[i];
            if (currentContact.getName().equals(name)) {
                System.out.println(currentContact);
                break;
            }
        }
        System.out.println("Haven't found you contact");
    }

    private void changePhone(Scanner scanner) {
        System.out.print("What is the name of the contact: ");
        String name=scanner.nextLine();
        for(int i=0;i<this.capacity;i++) {
            Contact currentContact = this.contacts[i];
            if (currentContact.getName().equals(name)) {
                System.out.print("What is the new phone of the contact: ");
                String newPhone=scanner.nextLine();
                currentContact.setPhone(newPhone);
                break;
            }
        }
        System.out.println("Haven't found you contact");
    }

    public static void main(String[] args) {
        Phonebook phonebook=new Phonebook();
        phonebook.read();
        // phonebook.print();
        phonebook.loopMenu();
    }
}
