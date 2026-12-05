package JAVA;
class student
{
    private int age;
    private String name;

    public void setName(String name){
        this.name=name;
    }

    public void setAge(int age){
        this.age=age;
    }


    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }
}


public class encapsulation {
    public static void main(String[] args) {
        student s=new student();
        s.setName("Dharmesh kumar");
        s.setAge(19);

        System.out.println("Name: "+ s.getName());
        System.out.println("Age: " + s.getAge());
    }
}
