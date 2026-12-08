package javastuff;

import java.util.Scanner;

public class ContactBase {
    private String name;
    private String surname;
    private String phone;

    public ContactBase (String[] splitStrings) {
        this.name = splitStrings[1];
        this.surname = splitStrings[2];
        this.phone = splitStrings[3];
    }
    public ContactBase() {
    }

    public String toLine() {
        return String.format("%s,%s,%s,%s\n",
                "Base",
                getName(),
                getSurname(),
                getPhone()
        );
    }

    public void readExtraProperties(Scanner scanner) {
    }

    public void setBaseAttributes(String[] splitStrings) {
        this.name = splitStrings[1];
        this.surname = splitStrings[2];
        this.phone = splitStrings[3];
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return String.format("name: %s, surname: %s, phone: %s",
                this.name,
                this.surname,
                this.phone);
    }
}
