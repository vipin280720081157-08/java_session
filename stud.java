public class stud {
    String stu_name;
    int roll_no;
    int mark;

    void stu(){
        System.out.println("name" + stu_name);
        System.out.println("roll no" + roll_no);
        System.out.println("mark" + mark);
    }
    public static void main(String[] args ){
        stud s1 = new stud();
        s1.stu_name = "pranesh";
        s1.roll_no = 64;
        s1.mark = 100;
        s1.stu();
        


    }
}
