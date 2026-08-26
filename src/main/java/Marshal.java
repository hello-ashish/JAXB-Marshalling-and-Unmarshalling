import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

// Converts a Student object into XML.
public class Marshal {

    public static void main(String[] args) throws Exception {

        // Create the object that will be converted to XML.
        Student student = new Student(101, "Rahul", "Java");

        // Create a JAXB context for the Student class.
        JAXBContext context = JAXBContext.newInstance(Student.class);

        // Create a marshaller to convert Java objects into XML.
        Marshaller marshaller = context.createMarshaller();

        // Format the generated XML with indentation.
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        // Write the XML document to the terminal.
        marshaller.marshal(student, System.out);
    }
}

// WorkFlow
/*
             Student.java
                  │
                  │
                  ▼
        Student object created
        id = 101
        name = Rahul
        course = Java
                  │
                  ▼
          JAXBContext
                  │
          understands Student
                  │
                  ▼
             Marshaller
                  │
                  │ marshal()
                  ▼
                XML
                  │
                  ▼
             System.out
                  │
                  ▼
              Terminal
*/