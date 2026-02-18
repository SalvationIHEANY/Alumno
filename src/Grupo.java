abstract class Grupo {
    private String id;

    public Grupo(String id) {
        this.id = id;
    }
    public abstract void addStudent(String id, Student student);
}
