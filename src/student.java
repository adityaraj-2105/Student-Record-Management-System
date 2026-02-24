// JAVA object
// POJO (plain old java object)

public class student {
    
    private int id;             // encapsulation
    private String name;        // encapsulation
    private int age;            // encapsulation
    private String course;      // encapsulation
    
    public student(int id, String name, int age, String course) {
        this.id=id;             // yaha pr "this" refers to current instance of "id"
        this.name=name;         // yaha pr "this" refers to current instance of "name"
        this.age=age;           // yaha pr "this" refers to current instance of "age"
        this.course=course;     // yaha pr "this" refers to current instance of "course"
    }

    public int getId() {                    // getter : private variable ka value bahar dena
        return id;
    }

    public void setName(String name) {      // setter : value update krna
        this.name=name;
    }

    public void seAage(int age) {           // setter : value update krna
        this.age = age;
    }

    public void setCourse(String course) {  // setter : value update krna
        this.course = course;
    }

    public String toString() {
        return "ID: " + id + ",Name: " + name + ",Age: " + age + ",Course: " + course;
    }
}
