import java.util.HashMap;

public class Main {
    public static double weeksleep(double input){
        double week = input * 7;
        return week;
    }
    public static double monthsleep(double input){
        double month = 4 * weeksleep(input);
        return  month;
    }
    public static double yearsleep(double input){
        double year = 52 * weeksleep(input);
        return year;
    }
    public static void sleepAvgOf(String name, double SleepPerNight){
        //HashMap<String per , String pe> map = new HashMap<>()

        System.out.println(name + " " + "you have slept " + weeksleep(SleepPerNight) + " hours this last week with an average of " + SleepPerNight + " hrs a night");
        System.out.println(name + " " + "you have slept " + monthsleep(SleepPerNight) + " hours this last month with an average of " + SleepPerNight + "  hrs a night");
        System.out.println(name + " " + "you have slept " + yearsleep(SleepPerNight) + " hours this last year with an average of " + SleepPerNight + "  hrs a night");
        System.out.println(name + " " + "you have slept " + (yearsleep(SleepPerNight)*10) + " hours for the past 10 years with an average of " + SleepPerNight + "  hrs a night");
        System.out.println(name + " " + "you have slept " + (yearsleep(SleepPerNight)*22) + " hours for the past 10 years with an average of " + SleepPerNight + "  hrs a night");


        System.out.println(" ");
    }
    public static String Am_I_training_enough(String name, String Goal){
        if(Goal.equals("I want to be more active and im just starting out") ){
            String MindSet = "Your mind set right now" + " name " + "Should be just getting your self to be there at first. Get used to going and understand this is a marathon not a race. Slowly build up the intensity step by step, brick by brick.Here is the golden rule tho for beginners it will take 3 weeks untill you see a result in your self, 8 weeks for those closests to you notice, and 12 weeks for strangers to notice a difference but rememeber "+ name + " consistency is key here without consticy you will not see the light at the end of the tunnel and trust me it's there and I beleive in you";
             return MindSet;
        }
        if(Goal.equals("I Go to the gym but I only go 2 to 3 times a week")){
            String  MindSet = "hey " + name + " right now your maintianing but if you want to really see how far you can go kick it upb to maybe 4 or 5 and make sure you active your muscles for each workout I beleiev in you";
            return MindSet;
        }
        return "";
    }
//    public static String lin(int x){
//        for(int i = 0; 0 < x; i++){
//            System.out.println("p");
//
//        }
//        return x+"";
//    }
    public static void main(String[] args){
//
//        sleepAvgOf("Dad", 9.0);
//        sleepAvgOf("Dan", 6.0);
        sleepAvgOf("Andy", 8.0);
        sleepAvgOf("Connor", 7.0);
        Am_I_training_enough("Christian", "I Go to the gym but I only go 2 to 3 times a week");
        sleepAvgOf("Valencia", 5.0);
        sleepAvgOf("noah", 7.0);
        sleepAvgOf("Mummy miou", 6.0);
        sleepAvgOf("Kika", 6.0);



    }


}