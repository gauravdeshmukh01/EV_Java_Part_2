// 1. Can "this" be used to make the diff between local and instance variable ?  yes
// 2. "this" can be used to call instance method
// 3. Can "this" passed as method argument ?  yes
// 4. Can we return "this" from a method ?  yes
// returning current object using this keyword

class Sample {

    Sample getObject() {
        return this;   // returning current object
    }

    public static void main(String[] args) {
        Sample s1 = new Sample();
        Sample s2 = s1.getObject();

        System.out.println(s1 == s2); // true (same object)
    }
}
