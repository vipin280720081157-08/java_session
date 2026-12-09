public class logical_operator {
    public static void main(String[] args){
        int attendance = 80;
        boolean feepaid = true;
        IO.println(attendance >= 75 && feepaid);

        boolean hasId = false;
        boolean haspass = true;
        
        IO.println(hasId || haspass);
        boolean isAbsent = false;
        IO.println(!isAbsent);

    }
}
