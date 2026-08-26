# JAXB Marshalling and Unmarshalling

A simple Java 17 Maven project that demonstrates how to convert a Java object to XML using JAXB marshalling and convert XML back into a Java object using JAXB unmarshalling.

## Technologies

- Java 17
- Maven
- Jakarta XML Binding (JAXB) 4

## Project Structure

```text
src/main/java/
├── Student.java   # JAXB-mapped model class
├── Marshal.java   # Converts a Student object to XML
└── Unmarshal.java # Converts XML to a Student object
```

## Prerequisites

- Java Development Kit (JDK) 17 or later
- Apache Maven

Check that Java and Maven are installed:

```bash
java -version
mvn -version
```

## Build the Project

Clone the repository, move into the project directory, and compile it with Maven:

```bash
git clone <repository-url>
cd SingleJAXB
mvn clean package
```

Maven downloads the required JAXB API and runtime dependencies automatically.

## Run the Examples

Run the marshalling example to convert a `Student` object into formatted XML:

```bash
mvn exec:java -Dexec.mainClass=Marshal
```

Expected output:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<student>
	<id>101</id>
	<name>Rahul</name>
	<course>Java</course>
</student>
```

Run the unmarshalling example to convert XML into a `Student` object:

```bash
mvn exec:java -Dexec.mainClass=Unmarshal
```

Expected output:

```text
ID: 101
Name: Rahul
Course: Java
```

## JAXB Workflow

1. `Student` is annotated with `@XmlRootElement` and `@XmlAccessorType`.
2. `JAXBContext` is created for the `Student` class.
3. A `Marshaller` converts the Java object to XML.
4. An `Unmarshaller` converts XML back to a Java object.

## License

This project is intended for learning and demonstration purposes.
