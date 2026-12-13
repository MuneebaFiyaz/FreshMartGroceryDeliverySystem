
package freshmart;

public class Administrator extends User {
    // Administrator-specific methods


    private String adminId;

    public Administrator(String adminId, String fullName,
                         String contactNumber, String emailAddress) {

        super(fullName, contactNumber, emailAddress);
        this.adminId = adminId;
    }

    public String getAdminId() {
        return adminId;
    }

    @Override
    public void displayDetails() {
        System.out.println("Administrator ID: " + adminId);
        System.out.println("Name: " + getFullName());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Email: " + getEmailAddress());
    }
}
