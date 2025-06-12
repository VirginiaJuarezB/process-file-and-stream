package ejercicio1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;


public class Csv {

   public Csv() { }

   public static void readFile(String filePath) {

      try (Stream<String> lines = Files.lines(Path.of(filePath))) {
         String[] array = lines.toArray(String[]::new);
         List<String> info = new ArrayList<>();
         List<Person> personas = new ArrayList<>();
         int counter = 0;
         for (String s : array) {
            var parts = s.split(":");

            if (parts[0] == null || parts[0].isEmpty()) {

               InvalidLineFormatException exception = new InvalidLineFormatException(counter, " no tiene nombre");
               System.err.println(exception);
            } else if (parts.length != 3) {
               InvalidLineFormatException exception = new InvalidLineFormatException(counter, " no tiene los campos correctos");
               System.err.println(exception);
            } else {
               int parts2 = Integer.parseInt(parts[2]);
               Person person = new Person(parts[0], parts[1], parts2);
               personas.add(person);
               info.add(Arrays.toString(parts));

            }
            counter++;

         }


            System.out.println("Personas menores de 25: ");
            filterPeople(personas).forEach(System.out::println);
            System.out.println();
            System.out.println("Personas cuyos nombres no comienzan por A: ");
            deletePeople(personas).forEach(System.out::println);
            System.out.println();
            System.out.println("Primera persona menor de 25 años que vive en Madrid");
            findCity(personas);
            System.out.println();
            System.out.println("Primera persona que vive en Barcelona");
            findBarcelona(personas);
            System.out.println();

            int numberofpeople = info.size();
            System.out.println("El número de personas correctas es : " + numberofpeople);

            int incorrectpeople = counter - numberofpeople;
            System.out.println("El número de personas incorrectas es: " + incorrectpeople);

      } catch (IOException ex) {
         throw new RuntimeException(ex);
      }

   }


   public static Stream<Person> filterPeople(List<Person> personas) {
      Stream<Person> streamPersonas = personas.stream();

      return  streamPersonas
              .filter(p -> p.getAge() < 25)
              .filter(p -> p.getAge() != 0);
   }

   public static Stream<Person> deletePeople(List<Person> personas){

      Stream<Person> streamPersonas = personas.stream();
       return  personas.stream()
               .filter(p -> !p.getName().startsWith("A"));

   }

   public static void findCity(List<Person> personas){
      Stream<Person> filteredPeople = filterPeople(personas);

      Optional<Person> optionalPerson = filteredPeople
              .filter(p -> "Madrid".equals(p.getTown()))
              .findFirst();
      if(optionalPerson.isPresent()){
         System.out.println(optionalPerson.get());
      }else {
         System.out.println("No se encontró ninguna persona menor de 25 años en Madrid");
      }
   }

   public static void findBarcelona(List<Person> personas){
      Stream<Person> filteredPeople =personas.stream();

      Optional<Person> optionalPerson = filteredPeople
              .filter(p -> "Barcelona".equals(p.getTown()))
              .findFirst();

      if(optionalPerson.isPresent()){
         System.out.println(optionalPerson.get());
      }else {
         System.out.println("No se encontró ninguna persona en Barcelona");
      }

   }

}









