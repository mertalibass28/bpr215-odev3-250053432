import java.util.Objects;

public class Contact {
    private final String name;
    private final String phone;
    private final String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Ad boş olamaz");
        }
        if (!isValidPhone(phone)) {
            throw new IllegalArgumentException(
                "Telefon tam 10 rakam olmalı ve 5 ile başlamalı: " + phone
            );
        }
        if (city == null || city.trim().isBlank()) {
            throw new IllegalArgumentException("Şehir boş olamaz");
        }
        this.name = name.trim();
        this.phone = phone;
        this.city = city.trim();
    }

    private boolean isValidPhone(String candidatePhone) {
        if (candidatePhone == null || candidatePhone.length() != 10
                || candidatePhone.charAt(0) != '5') {
            return false;
        }
        for (int index = 0; index < candidatePhone.length(); index++) {
            if (!Character.isDigit(candidatePhone.charAt(index))) {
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
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact)) {
            return false;
        }
        Contact otherContact = (Contact) other;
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
