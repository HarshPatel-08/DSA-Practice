package OOPS.Assigment1;

public class assi1_que5 {
    public static  void main(String[] args) {
        holiday [] holidays = new holiday[3];
        holidays [0] = new holiday("rakshabandhan","august",9);
        holidays [1] = new holiday("Independence day","august",15);
        holidays [2] = new holiday("Janmashtami","september",16);

        for (int i = 0; i < holidays.length; i++) {
            System.out.println(holidays[i].getDay());
        }
        System.out.println("avarage day :"+holiday.avgdate(holidays));
        System.out.println(holiday.issamemonth(holidays[0],holidays[2]));
        System.out.println(holiday.issamemonth(holidays[0],holidays[1]));
    }
}
class  holiday {
    String dayname ;
    int day ;
    String month ;

    public holiday(String dayname, String month, int day) {
        this.dayname = dayname;
        this.month = month;
        this.day = day;
    }
        public static double avgdate(holiday [] holidays){
        int total = 0;
            for (int i = 0; i < holidays.length ; i++) {
               total += holidays[i].getDay();
            }
            return total / holidays.length;
        }

    public static boolean issamemonth(holiday h1,holiday h2){
        return h1.getMonth().equals(h2.getMonth());
    }

    public String getMonth() {
        return month;
    }
    public  int getDay() {
        return day;
    }
    public void displaydetails(){
        System.out.println(dayname +" : "+ month + " : "+day);
    }

}