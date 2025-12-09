import javax.xml.namespace.QName;

public class lab7assignment1 {
    public void main(String[] args) {
        Student s1 = new Student("kaan",19);
        s1.age = 19;
        s1.name = "Arda";

        s1.printStudentInfo();



        // ==== Question 1,2,3 ====
        //Student s1 = new Student();
        //        s1.age = 19;
        //        s1.name = "kaan";
        // If I don't give any value to name & age it gives an error,
            // because we didn't declare any value in Student.java


        // ==== Question 4 ====
        // I didn't get any errors but my:  Student s1 = new Student("kaan",19); code used the parameterized constructor

    }
}
