// object reference and this keyword example

// Student class (non-public)
class Student {

    String name;
    String subject;

    // Method to set values
    void setValues(String name, String subject) {
        this.name = name;       // this refers to current object
        this.subject = subject;
    }

    // Method to print details
    void printDetails() {
        System.out.println(this.hashCode());      // prints object reference hash
        System.out.println("Name: " + this.name);
        System.out.println("Subject: " + this.subject);
    }
}

// Public class (file name must be Jan_16_1.java)
public class Jan_16_1 {

    public static void main(String[] args) {

        // First object
        Student st = new Student();
        System.out.println("Vaibhav " + st.hashCode()); // hash before setting values
        st.setValues("Vaibhav", "Java");
        st.printDetails();

        // New object assigned to same reference
        st = new Student();
        System.out.println("Sanjay " + st.hashCode()); // new object → new hash
        st.setValues("Sanjay", "Python");
        st.printDetails();
    }
}
