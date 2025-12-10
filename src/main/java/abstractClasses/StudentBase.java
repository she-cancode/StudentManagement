package abstractClasses;

public abstract class StudentBase {
    private String name;
    private int id;

    public StudentBase(String name, int id) {
        this.setName(name);
        this.setId(id);
    }

    public abstract void displayInfo();

    public abstract void calculateGrade();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
