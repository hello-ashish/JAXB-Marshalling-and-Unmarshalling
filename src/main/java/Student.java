import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Student {

    private int id;
    private String name;
    private String course;

    public Student() {
        // required for unmarshalling
    }

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // getter methods for id, name, course.
    public int getId() {return id;}
    public String getName() {return name;}
    public String getCourse() {return course;}

    // setter methods for id, name, course.
    public void setId(int id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setCourse(String course) {this.course = course;}
}