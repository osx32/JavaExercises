class Student{
    private String name;
    private Integer age;

    public void setName(String name){
        this.name = name;
    }

    public void setAge(Integer age){
        if(age<=0){
            System.out.println("You input wrong number");
            this.age = null;
        }
        else if(age > 0) this.age = age;

    }

    public String getName(){
        return name;
    }

    public Integer getAge(){
        return age;
    }
}

public class EncapsulationExample2 {
    public static void main(String[] args) {
        Student kaan = new Student();
        kaan.setName("Kaan");
        kaan.setAge(32);
        System.out.println(kaan.getName());
        System.out.println(kaan.getAge());
    }
}
