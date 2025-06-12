package ejercicio1;

public class Person {

    private String name;
    private String town;
    private int age;


    public Person(String name, String town, int age) {
        this.name = name;
        this.town = town;
        this.age = age;

    }

    public Person(String name ) {
        this.name = name;
        this.age = 0;

    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTown() {
        return (town != "") ? this.town : "unknown";
    }

    public void setTown(String town) {
        this.town = town;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        String strage = (age != 0) ? Integer.toString(age) : "edad desconocida";
        return
                "Name: " + name +
                " Town: " + getTown() +
                " Age: " + strage
                ;
    }
}
