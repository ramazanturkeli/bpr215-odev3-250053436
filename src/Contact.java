import java.util.Objects;

public class Contact {
    private String name;
    private String phone;
    private String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (!isValidPhone(phone)) {
            throw new IllegalArgumentException("Phone must be 10 digits and start with 5.");
        }
        if (city == null || city.trim().isBlank()) {
            throw new IllegalArgumentException("City cannot be blank.");
        }

        this.name = name.trim();
        this.phone = phone;
        this.city = city.trim();
    }

    private boolean isValidPhone(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 10 || !phoneNumber.startsWith("5")) {
            return false;
        }
        for (int index = 0; index < phoneNumber.length(); index++) {
            if (!Character.isDigit(phoneNumber.charAt(index))) {
                return false;
            }
        }
        return true;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (!(otherObject instanceof Contact)) {
            return false;
        }
        Contact otherContact = (Contact) otherObject;
        return Objects.equals(this.phone, otherContact.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }

    @Override
    public String toString() {
        return name + " - " + phone + " (" + city + ")";
    }
}