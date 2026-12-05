package JAVA;

class BCA{
    private String name;
    private int marks;
    private int total_marks=500;

    public void setDetail(String name,int marks){
        this.name=name;
        this.marks=marks;
    }

    public String getName(){
        return name;
    }

    public int getMarks(){
        return marks;
    }

    public double calculatePercentage(){
        return marks/total_marks;
    }

    public void printMarksheet(){
        System.out.println("Name:"+ getName() +"marks obtained:"+ getMarks());
        System.out.printf("Percentage: %.2",calculatePercentage());
    }
}

class firstYear extends BCA{
    public void printMarksheet1() {
        System.out.println("----\tThird Year BCA student: ");
        printMarksheet();
    }
}

class secondYear extends BCA{
    public void printMarksheet2() {
        System.out.println("----\tSecond Year BCA student: ");
        printMarksheet();
    }

}

class thirdYear extends BCA{
       public void printMarksheet3() {
           System.out.println("----\tThird Year BCA student: ");
           printMarksheet();
       }
}

public class inheritance {
   public static void main(String[] args) {
     firstYear s1=new firstYear();
     s1.setDetail("Dharmesh Kumar",548);

   }
}








/*
    getinput()
    getoutput()
    calculate percentage()
*/