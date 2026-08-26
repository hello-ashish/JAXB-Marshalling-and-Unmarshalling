import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

public class Marshal {

    public static void main(String[] args) throws Exception {

        Student student = new Student(101, "Rahul", "Java");

        JAXBContext context = JAXBContext.newInstance(Student.class);

        Marshaller marshaller = context.createMarshaller();

        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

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