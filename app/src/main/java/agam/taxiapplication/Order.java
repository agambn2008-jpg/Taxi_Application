package agam.taxiapplication;

import java.io.Serializable;

public class Order implements Serializable {


    int age;
    String location;
    String mail;
    String phoneNumber;


    public void setAge(int age) {
        this.age = age;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getAge() {
        return age;
    }


    public String getLocation() {
        return location;
    }

    public Order() {
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getMail() {
        return mail;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Order(int age, String etLocation) {
        this.age = age;
        this.location = etLocation;
    }

    @Override
    public String toString() {
        return "age=" + age + '\n' +
                "your location: " + location + "\n" +
                "your mail: " + mail + "\n" +
                "your phoneNumber: " + phoneNumber + "\n\n";
    }
}


