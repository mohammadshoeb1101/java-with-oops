package Strings;

public class Strings {
    public static void main(String[] args) {
        String greeting = "Hello";
        String text = "asdfghjytreioplkjhdrgk";

        System.out.println(greeting);
        System.out.println("Upper Case:"+greeting.toUpperCase());
        System.out.println("Lower Case:"+greeting.toLowerCase());

        String sentence = "To find the index of the strings";
        System.out.println("Index:"+ sentence.indexOf("the"));

        System.out.println(text);
        System.out.println("Text Length of the string is:" + text.length());
        System.out.println("Upper Case:"+ text.toUpperCase());
        System.out.println("Lower Case:"+text.toLowerCase());
    }
}
