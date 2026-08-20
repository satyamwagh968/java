public class stringbuilders {
    public static void main(String args[] ){

        // print string using stringbuilder
        StringBuilder sb = new StringBuilder("satyam");
        System.out.print("the string is: ");
        System.out.println(sb);    
        // print char at index '0'
        System.out.print("print alfabet at index zero: ");
    System.out.println(sb.charAt(0));

    // set a chr at index '0'   
    System.out.print("set car at index 0: ");
        sb.setCharAt(0, 'a');
        System.out.println(sb);

    //   print length of string
    System.out.print("length of string: ");
        System.out.println(sb.length());

    //   insert at index '0'
    System.out.print("add 'w' at index zero: ");
        sb.insert(0, 'w');
        System.out.println(sb);

        // delete 
        System.out.print("delete at 'w' index zero to one: ");
        sb.delete(0, 1);
        System.out.println(sb);

        // append
        System.out.print("add alfabet 'w' at the end: ");
        sb.append('w');
        System.out.println(sb);
    }
    
}
