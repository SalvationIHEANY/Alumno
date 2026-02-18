public class Student {
    private String name;
    private String firstname;
    private String lastname;
    private float[] quarterNote;
    private int dni;

    public Student(String name, String firstname, String lastname){
        this.name = name;
        this.firstname = firstname;
        this.lastname = lastname;
        quarterNote = new float[3];
    }
    @Override
    public String toString(){
        return name + " " + firstname + " " + lastname + " " + note [0];
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public float[] setQuarterNote(float quarter, float note) {
        return quarterNote[quarter - 1] = note;
    }
    public float getNotaMedia(){
        float note;
        float avgNote = (note[0] + note[1] + note[2]) / 3;
        return avgNote;
    }
    public void showAvgNote() {
        System.out.println(getNotaMedia());
    }
}
