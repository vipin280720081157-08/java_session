class Stud {

    private String name;
    private int marks;

    public void setName(String name){
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setMarks(int marks){
        if(marks > 0 && marks<=100){
            this.marks = marks;
        }else{
            System.out.println("Invalid marks");
        }
        
    }

    public int getMarks() {
        return marks;
    }    
}

class encap_getter_setter {
    public static void main(String[] args) {
        Stud s1 = new Stud();
        s1.setName("ABCD");
        s1.setMarks(90);
        System.out.println("Name: " + s1.getName());
        System.out.println("Marks: " + s1.getMarks());
    }
}