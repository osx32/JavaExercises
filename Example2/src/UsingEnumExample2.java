
enum Days{
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}

class Check2{
    public void getDay(Days chechkDay){

        if(chechkDay == Days.SATURDAY ||  chechkDay == Days.SUNDAY){
            System.out.println("Weekend");
        }
        else{ System.out.println("Week"); }
    }
}


public class UsingEnumExample2 {
    public static void main(String[] args) {
        Check2 check = new Check2();
        check.getDay(Days.SATURDAY);
        check.getDay(Days.MONDAY);
    }

}
