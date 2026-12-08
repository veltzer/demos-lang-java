package javastuff;

import java.util.Scanner;

public final class ContactServiceProvider extends ContactBase {
    private String occupation;


    public ContactServiceProvider(String[] splitStrings) {
        super(splitStrings);
        setOccupation(splitStrings[4]);
    }
    public ContactServiceProvider() {
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }
    @Override
    public String toLine() {
        return String.format("%s,%s,%s,%s,%s\n",
                "ServiceProvider",
                getName(),
                getSurname(),
                getPhone(),
                getOccupation()
        );
    }
    @Override
    public void readExtraProperties(Scanner scanner) {
        System.out.print("What occupation: ");
        String occupation=scanner.nextLine();
        setOccupation(occupation);
    }
}
