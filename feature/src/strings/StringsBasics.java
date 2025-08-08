package strings;

import java.util.Arrays;

public class StringsBasics{

    public static void main(String[] args){
        System.out.println("===== String methods =====");
        System.out.println();

        String s = " hello ";
        System.out.println("s.length(): " + s.length());                    // 7
        System.out.println("s.contains(\"he\"): " + s.contains("he"));        // true
        System.out.println("s.isEmpty: " + s.isEmpty());                    // false
        System.out.println("s.toUpperCase(): " + s.toUpperCase());            //  HELLO
        System.out.println("s.startsWith(\"h\"): " + s.startsWith("h"));    // false
        System.out.println("s.endsWith(\" \"): " + s.endsWith(" "));            // true
        System.out.println("s.replace(\"ll\", \"LL\"): " + s.replace("ll", "LL"));    // heLLo
        System.out.println("s.trim(): " + s.trim());                        // hello
        System.out.println("s.strip(): " + s.strip());                        // hello
        System.out.println("s.substring(0, 3): " + s.substring(0, 3));        //  he
        System.out.println("Arrays.toString(s.getBytes()): "
                + Arrays.toString(s.getBytes()));    // [32, 104, 101, 108, 108, 111, 32]
        System.out.println("Arrays.toString(s.toCharArray()): "
                + Arrays.toString(s.toCharArray()));    // [ , h, e, l, l, o,  ]
        System.out.println("s.charAt(1): " + s.charAt(1));                    // h
        System.out.println("Arrays.toString(s.split(\"e\")): "
                + Arrays.toString(s.split("e")));                    // [ h, llo ]
        System.out.println(s);



        System.out.println("===== Escape sequences =====");
        System.out.println();

        System.out.println("My favourite book is \"The one thing\" by Gary Keller.");
        System.out.println("Path to the source code: D:\\Java\\sources");

		/*
		 	\t - tab.
			\b - backspace (a step backward in the text or deletion of a single character).
			\n - new line.
			\r - carriage return. ()
			\f - form feed.
			\' single quote.
			\" double quote.
			\\ backslash.
		 */

        System.out.println("some text line 1\nsome text line 2");

        System.out.println("Unicode characters, \u00A9 IT-Bulls.com");// hello

    }
}
