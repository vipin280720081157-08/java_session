class emp {
    private int salary = 30000;
    int age = 18;
    protected String dept = "IT";
    public String name  = "xyz";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);23
        System.out.println(name);
    }
}

class accessmodifier{
    public static void main(String[] args){
        emp e1 = new emp();
        e1.displayDetails();
        System.out.println("Name" + e1.name);
        System.out.println("Age" + e1.age);
        System.out.println("Department" + e1.dept);
    }
}