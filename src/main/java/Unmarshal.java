import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import java.io.StringReader;

public class Unmarshal {
    public static void main(String[] args) throws Exception {
        // XML data to be converted into a Student object.
        String xml =
                "<student>" +
                "<id>101</id>" +
                "<name>Rahul</name>" +
                "<course>Java</course>" +
                "</student>";

        // Create a JAXB context for the Student class.
        JAXBContext context = JAXBContext.newInstance(Student.class);

        // Create an unmarshaller to convert XML into Java objects.
        Unmarshaller unmarshaller = context.createUnmarshaller();

        // Read the XML string and convert it into a Student object.
        Student student = (Student) unmarshaller.unmarshal(new StringReader(xml));

        // Display the values read from the XML document.
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Course: " + student.getCourse());
    }
}