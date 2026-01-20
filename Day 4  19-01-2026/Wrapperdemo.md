# Wrapper Classes in Java

## Primitive Types and Wrapper Classes

| Primitive | Wrapper |
|---------|---------|
| int | Integer |
| float | Float |
| char | Character |
| byte | Byte |
| short | Short |
| boolean | Boolean |
| long | Long |
| double | Double |

---

## What is a Wrapper Class?

A **wrapper class** is a predefined Java class that converts a **primitive data type into an object**.

Primitive → Object = **Boxing (Wrapping)**  
Object → Primitive = **Unboxing (Unwrapping)**

---

## Boxing (Primitive → Object)

### Using valueOf() (Recommended)
```java
int x = 10;
Integer i = Integer.valueOf(x);

Using constructor (Deprecated)
Integer i = new Integer(10);   // deprecated

Unboxing (Object → Primitive)
Using xxxValue() methods
Integer i = Integer.valueOf(20);
int x = i.intValue();

Common methods:

intValue()

longValue()

doubleValue()

byteValue()

shortValue()


Auto Boxing (Java 5+)
int x = 10;
Integer i = x;   // automatic boxing

Auto Unboxing (Java 5+)
Integer i = 30;
int y = i;       // automatic unboxing


String to Primitive Conversion (parse methods)
String n = "1991";
int yr = Integer.parseInt(n);


Rules:

String must be numeric
Otherwise NumberFormatException occurs


Other parse methods:

Double.parseDouble()

Long.parseLong()

Float.parseFloat()



Wrapper Utility: String.valueOf()

Converts primitive or object to String

int n = 100;
String s = String.valueOf(n);



Method Reference with Wrapper / String
Lambda Expression
Function<Integer, String> fn = n -> String.valueOf(n);


Method Reference (Cleaner)
Function<Integer, String> fn1 = String::valueOf;


Explanation:

Function<T, R>

Input: Integer

Output: String

JVM maps: apply(n) → String.valueOf(n)



Why Wrapper Classes Are Needed?

Collections store objects only

Used in Generics

Provide utility methods

Support null values

Required in Streams & Functional programming



One-line Exam Definitions

Wrapper class: Converts primitive into object

Boxing: Primitive → Wrapper

Unboxing: Wrapper → Primitive

Auto boxing/unboxing: Automatic conversion by JVM

parseInt(): Converts String to primitive

valueOf(): Converts primitive/object to wrapper or String




Simple Example with Collection
ArrayList<Integer> list = new ArrayList<>();
list.add(10);   // auto boxing