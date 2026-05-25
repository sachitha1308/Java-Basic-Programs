import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;
 class Doctor
 {
     String Name;
     String Expertise;
     int Experience;
     int ConsultingTime;
     String Qualification;
      
     Doctor(String Name,String Expertise,int Experience,int ConsultingTime,String Qualification)
     {
         this.Name = Name;
         this.Expertise = Expertise;
         this.Experience = Experience;
         this.ConsultingTime = ConsultingTime;
         this.Qualification =Qualification;
     }
     public String toString() {
        return Name + " - " + Expertise + " - " +
               Experience + " years - " +
               ConsultingTime + " mins - " + Qualification;
    }


 }

public class Solution {

    public static void main(String[] args)
    {
       Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        List<Doctor> doctor = new ArrayList<>();
        String Name = scan.next();
        String Expertise = scan.next();
       int Experience = scan.nextInt();
       int ConsultingTime = scan.nextInt();
        String Qualification = scan.next();
           doctor.add(new Doctor(Name,Expertise,Experience,ConsultingTime,Qualification));
        
        
        String Choice = scan.next();
        for(int index=0;index<N;index++)
        {
        String Name = scan.next();
        String Expertise = scan.next();
       int Experience = scan.nextInt();
       int ConsultingTime = scan.nextInt();
        String Qualification = scan.nextLine();
           doctor.add(new Doctor(Name,Expertise,Experience,ConsultingTime,Qualification));
        }
          switch (Choice)
          {
              case "expertise":
              doctor.sort((o1,o2) ->  o2.Expertise.compareTo(o1.Expertise));
                  break;
                   
              case "consulting":
                doctor.sort((o1, o2) -> Integer.compare(o1.ConsultingTime, o2.ConsultingTime));
                break;

            case "experience":
                doctor.sort((o1, o2) -> Integer.compare(o2.Experience, o1.Experience));
                break;
        }

        for (Doctor d : doctor) {
            System.out.println(d);
        }
    
}
        
    }
