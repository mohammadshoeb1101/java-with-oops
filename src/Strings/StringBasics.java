package Strings;



public class StringBasics {
    public static void main(String[] args) {

        // isEmpty
//        String str = "  Java    ";
//        System.out.println(str);
//        System.out.println("String Length:"+str.length());
//        System.out.println("String Index:"+str.charAt(1));
//        System.out.println("String IsEmpty:"+str.isEmpty());
//        System.out.println("String IsBlank:"+str.isBlank());
//        str.trim();
//        System.out.println("Trim method:"+str.trim());

//        Substring
//        String str = "Java is an object oriented programming language.";
//        System.out.println(str);
//        System.out.println(str.toLowerCase());
//        System.out.println(str.toUpperCase());
//        System.out.println(str.length());
//        System.out.println(str.isBlank());
//        System.out.println(str.isEmpty());
//        System.out.println(str.trim());
//        str = str.trim();
//        System.out.println(str.charAt(6));
//        System.out.println(str.substring(12,17));
//        System.out.println(str.indexOf("object"));
//        System.out.println(str.contains("is"));
//        System.out.println(str.startsWith("Java"));
//
//        int num = 5123;
//        String str2 = String.valueOf(num);
//        System.out.println(num+1);
//        System.out.println(str2 + 1);

        String name = "My name is Shuaib";
        System.out.println(name.length());
        System.out.println(name.indexOf("S"));
        System.out.println(name.startsWith("My na"));
        System.out.println(name.startsWith("Shuaib"));
        System.out.println(name.startsWith("ame is"));
        System.out.println(name.startsWith("name is"));
        System.out.println("End:"+name.endsWith(" Shuaib"));
        System.out.println("End:"+name.endsWith("name is"));

        //Converting String to Char
        String myName = "Muhammad ";
        char[] crr = myName.toCharArray();

        // Print the char array
        for(char ch: crr){
            System.out.println("Value of char:" + ch);
        }

         //split -> output -> String array
        String input = "My,name,is,muhammad,shuaib";
        String[] words = input.split(",");
        for (String str : words){
            System.out.println(str);
        }

        //Replace
        String name2 = "Aadam";
        name2 = name2.replace('d', 'z');
        System.out.println(name2);


        //Concatenation
        String firstName = "Muhammad";
        String lastName = "Shuaib";
        System.out.println(firstName + " " + lastName);
        System.out.println( firstName. concat (lastName));

        //Concatenation in sentence
        String yourName = "Ahmed";
        int age = 23;
        System.out.println("Your name is"  +  (yourName)  + "and your age is " + age + ":");


        String a = "Java";
        String b= "is";
        String c = "fun";
        System.out.println( a. concat(b) . concat(c));

        //Addition of numbers
        int d= 12;
        int e= 70;
        int f=d+e;
        System.out.println("Addition of numbers:"+f);

        //Concatenation of Strings
        String x= "10";
        String y = "20";
        String z = x + y;
        System.out.println("Concatenation of Strings:"+z);

        // Addition of  a string & a number
        String v= "20";
        int m = 30;
        String k = v + m;
        System.out.println("String & Number:"+ (v + m));

        System.out.println("Java is an \"object\"  oriented programming language.");
        System.out.println("My name is \"Muhammad\" Shuaib");
        System.out.println("I am  a \"MCA\" student.");
        System.out.println("It\'s alright.");
        System.out.println("Hello\nWorld");                                        // \n >---  for next line
        System.out.println("Hi\tJava");                                            //\t >--- for space
//        String line = "Java is object oriented programming language.";
//        System.out.println("Line:"+line.length());
//        System.out.println("Line:"+line.toUpperCase());
//        System.out.println("Line:"+line.toLowerCase());
//        System.out.println("Line:"+line.charAt(2));
//        System.out.println("Line:"+line.indexOf("object"));
//        String str = "Java";
//        String s = new String("Programming");
//
//        String firstName = "Mohammad";
//        String lastName = new String("Shoeb");
//
//        System.out.println(str.length());
//        System.out.println(s.toLowerCase());
//        System.out.println(s.toUpperCase());
//        System.out.println(s.indexOf(0));
//
//        System.out.println(firstName + lastName);
//        System.out.println("First name in Upper Case:"+firstName.toUpperCase());
//        System.out.println("First Name in Lower Case:"+firstName.toLowerCase());
//        System.out.println("First Name:"+firstName.charAt(0));
//        System.out.println("First Name:"+firstName.charAt(1));
//        System.out.println("First Name:"+firstName.charAt(2));
//        System.out.println("First Name:"+firstName.charAt(3));
//        System.out.println("First Name:"+firstName.charAt(4));
//        System.out.println("First Name:"+firstName.charAt(5));
//        System.out.println("First Name:"+firstName.charAt(6));
//        System.out.println("First Name:"+firstName.charAt(7));
//
//        System.out.println("Last name in Upper Case:"+lastName.toUpperCase());
//        System.out.println("Last Name in Lower case:"+lastName.toLowerCase());
//        System.out.println("Last Name length:"+lastName.length());
//        System.out.println("Last Name:"+lastName.charAt(0));
//        System.out.println("Last Name:"+lastName.charAt(1));
//        System.out.println("Last Name:"+lastName.charAt(2));
//        System.out.println("Last Name:"+lastName.charAt(3));
//        System.out.println("Last Name:"+lastName.charAt(4));

        // String is immutable
//        String name = "Ahmed";
//        name = "Ali";
//        System.out.println(name);

        // Strings Comparison (==, .equals, .equalsIqnoreCase)
//        String name1 = "Java";
//        String name2= "JAva";
//         if(name1.equalsIgnoreCase(name2)){
//             System.out.println("Both strings are equal");
//         } else {
//             System.out.println("Both strings are not equal.");
//         }


    }
}
