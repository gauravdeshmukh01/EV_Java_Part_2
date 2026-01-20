class Test
{
    // var name = "learning java";  // not allowed at class level
    // static var x = 10;           // var cannot be static
    // var cannot be used as method parameter
    // var cannot be used as return type

    public static void main(String... s)
    {
        // var allows the compiler to infer the variable type at compile time
        // it is local variable type inference (Java 10+)

        var n1 = 0xFF;              // hexadecimal → 255

        char c = '\u0042';          // Unicode for 'B'
        var inr = '\u20B9';         // Unicode for ₹ (Indian Rupee)

        int n = 010;                // octal → 8
        byte b = 100;               // byte range -128 to 127

        // type conversion
        int x = b;                  // implicit casting (byte → int)

        System.out.println("Value of n is " + n);
        System.out.println("Value of n1 is " + n1);
        System.out.println("Value of x is " + x);
        System.out.println("Value of c using unicode is " + c);
        System.out.println("Value of inr using unicode is " + inr);

        int y = 120;
        byte b1 = (byte) y;         // explicit casting (no overflow)
        System.out.println("Value of b1 is " + b1);

        int y1 = 130;
        byte b2 = (byte) y1;        // explicit casting (overflow)
        System.out.println("Value of b2 is " + b2);

        System.out.println("Max range of byte " + Byte.MAX_VALUE);
        System.out.println("Min range of byte " + Byte.MIN_VALUE);
    }
}


