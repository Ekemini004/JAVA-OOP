public class Test{
    String name;
    int age;


    public Test(){
        this.name = "human";
        this.age = 1;
    }

    public Test(String name, int age, String state){
        this.name = name;
        this.age = age;
        this();
    }

    public static void main(String [] args){

    Test myTest = new Test();
    
    System.out.println(myTest.name);

    String school = "babcock";

}

}


    