import java.util.*;

public class collection_list2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> validNumbers = new ArrayList<>();

        System.out.println("Enter values:");
        String input = sc.nextLine();

        String numbers[] = input.split(" ");
        boolean hasInvalidInputs = false;

        for(String i : numbers){
            try{
                validNumbers.add(Integer.parseInt(i));
            }
            catch (NumberFormatException e){
                hasInvalidInputs = true;
            }
        }
        if(validNumbers.isEmpty()){
            System.out.println("No valid intergers to calculate average");
        }else{
            double sum = 0;
            for (int number : validNumbers){
                sum+=number;
            }
            double average = sum / validNumbers.size();
            System.out.println("Average :" +average);
        }
       sc.close();
    }
}
