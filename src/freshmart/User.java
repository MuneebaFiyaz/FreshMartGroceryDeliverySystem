
package freshmart;

import java.io.Serializable;

public abstract class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fullName;
    private String contactNumber;
    private String emailAddress;

    public User(String fullName, String contactNumber, String emailAddress) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (contactNumber == null || contactNumber.isBlank()) {
            throw new IllegalArgumentException("Contact number cannot be empty.");
        }
        if (emailAddress == null || !emailAddress.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.emailAddress = emailAddress;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.fullName = fullName;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.isBlank()) {
            throw new IllegalArgumentException("Contact number cannot be empty.");
        }
        this.contactNumber = contactNumber;
    }

    public void setEmailAddress(String emailAddress) {
        if (emailAddress == null || !emailAddress.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.emailAddress = emailAddress;
    }

    // This is the shared display contract, but each user type supplies its own details.
    public abstract void displayDetails();
}
