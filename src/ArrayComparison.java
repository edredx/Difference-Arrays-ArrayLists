import java.util.ArrayList;
import java.util.Arrays;

public class ArrayComparison {
    public static void main(String[] args) {

        // Regular array with 3 student names
        // Once created, the size of the array cannot change
        String[] students = {"John", "Mike", "Sarah"};

        System.out.println("Regular Array");
        System.out.println("Students: " + Arrays.toString(students));
        System.out.println("Size: " + students.length);

        // Accessing the first student using index 0
        System.out.println("First student: " + students[0]);

        // We can change a name but the size stays the same
        students[1] = "James";
        System.out.println("Updated array: " + Arrays.toString(students));

        System.out.println();

        // ArrayList can grow or shrink as needed
        ArrayList<String> studentList = new ArrayList<>();

        studentList.add("John");
        studentList.add("Mike");
        studentList.add("Sarah");

        System.out.println("ArrayList");
        System.out.println("Students: " + studentList);
        System.out.println("Size: " + studentList.size());

        // ArrayList uses get instead of brackets
        System.out.println("First student: " + studentList.get(0));

        // Using set to change a name in the list
        studentList.set(1, "James");
        System.out.println("Updated list: " + studentList);

        // Unlike an array, we can easily add another student
        studentList.add("David");
        System.out.println("After adding: " + studentList);
        System.out.println("New size: " + studentList.size());

        // We can also remove a student and the size changes
        studentList.remove("John");
        System.out.println("After removing: " + studentList);
        System.out.println("Final size: " + studentList.size());
    }
}
