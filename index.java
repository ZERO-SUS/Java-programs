public class index{
    public static void main(String[]  args){
        String name = " hello bro ";
        System.out.println(name);

        System.out.println(name.charAt(5));

        System.out.println(name.indexOf("e"));
        System.out.println(name.lastIndexOf("o"));

        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());        

        System.out.println(name.trim());
        
        System.out.println(name.replace("o","k"));
        System.out.println(name.isEmpty());
    }
}