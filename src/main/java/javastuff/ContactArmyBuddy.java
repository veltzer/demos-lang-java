package javastuff;

import java.util.Scanner;

public final class ContactArmyBuddy extends ContactBase {
    private String armyid;

    public ContactArmyBuddy(String[] splitStrings) {
        super(splitStrings);
        setArmyid(splitStrings[4]);
    }
    public ContactArmyBuddy() {

    }

    public String getArmyid() {
        return armyid;
    }

    public void setArmyid(String armyid) {
        this.armyid = armyid;
    }
    @Override
    public String toLine() {
        return String.format("%s,%s,%s,%s,%s\n",
                "ArmyBuddy",
                getName(),
                getSurname(),
                getPhone(),
                getArmyid()
        );
    }
    @Override
    public void readExtraProperties(Scanner scanner) {
        System.out.print("What armyid: ");
        String armyid=scanner.nextLine();
        setArmyid(armyid);
    }
}
