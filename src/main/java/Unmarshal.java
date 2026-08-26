import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import java.io.StringReader;

public class Unmarshal {
    public static void main(String[] args) throws Exception {

        String xml =
                "<student>" +
                "<id>101</id>" +
                "<name>Rahul</name>" +
                "<course>Java</course>" +
                "</student>";

        JAXBContext context = JAXBContext.newInstance(Student.class);

        Unmarshaller unmarshaller = context.createUnmarshaller();

        Student student = (Student) unmarshaller.unmarshal(new StringReader(xml));

        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Course: " + student.getCourse());
    }
}