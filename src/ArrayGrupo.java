public class ArrayGrupo extends Grupo {
    public Student[] students;
    public ArrayGrupo(String id){
        super(id);
        this.students = new Student[0];
    }

    public void addStudent(String id, Student student){
        Student[] newStudent = new Student[students.length +1];

        for (int i = 0; i < students.length; i++) {
            newStudent[i] = students[i];
        }
        newStudent[newStudent.length - 1] = student;
    }
}
