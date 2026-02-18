import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Student student1 = new Student("Paco", "Ramiro", "Ramirez");
        Student student2 = new Student("Esteban", "Alvarez", "Aurelio");
        Student student3 = new Student("Sergio", "Escortell", "Serrano");
        Student student4 = new Student("Fabio", "Zamudio", "Grimaldo");
        System.out.println(student4);
        list.add(student1);
        list.add(student2);
        list.add(student3);
        list.add(student4);

        boolean end = false;
        while (!end) {
            Scanner scanner = new Scanner(System.in);
            String answer;
            System.out.println("Choose the student (Y/N)");
            answer = scanner.next();
            if (answer.toUpperCase().equals("N")) {
                end = true;
            } else {
                System.out.println("Search the student (name of student)");
                answer = scanner.next();
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).getName().equals(answer)) {
                        Student provisionalStudent = list.get(i);
                        System.out.println("Student found");
                        System.out.println(list.get(i));
                        System.out.println("Change note (Y/N)");
                        answer = scanner.next();
                        if (answer.toUpperCase().equals("N")) {
                            end = true;
                        } else {
                            float note;
                            int quarter;
                            System.out.println("Whitch quarter");
                            quarter = scanner.nextInt();

                            System.out.println("Write the new note (0..10)");
                            note = scanner.nextFloat();
                            provisionalStudent.setNotaMedia(quarter, note);
                            System.out.println(provisionalStudent);
                        }
                    } else {
                        end = true;
                    }
                }
            }
        }


    }
}
