public class Person {
    protected String name,id;
    protected int age;
    public Person (String name, String id, int age){
        this.name = name;
        this.id = id;
        this.age = age;
    }
    public String getDetails(){
        return "Name: " + name +
                "\nID: " + id +
                "\nAge: " + age;
    }
    public void updateAge(int age) {
        if (age > 0) this.age = age;
    }
    public String getName(){
        return name;
    }
}
