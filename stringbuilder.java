class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        

        sb.append(" Programming");
        System.out.println("Append: " + sb);

        
        sb.insert(4, " Language");
        System.out.println("Insert: " + sb);

        
        sb.delete(4, 13);
        System.out.println("Delete: " + sb);

        
        sb.deleteCharAt(0);
        System.out.println("DeleteCharAt: " + sb);

        
        sb.replace(0, 3, "Python");
        System.out.println("Replace: " + sb);
        
        
        System.out.println("Character: " + sb.charAt(0));

        
        System.out.println("Length: " + sb.length());
    
        System.out.println("Capacity: " + sb.capacity());

        sb.setCharAt(1,'b');
        System.out.println("SetCharAt: " + sb);
    
        sb.reverse();
        System.out.println("Reverse: " + sb);

    }
}