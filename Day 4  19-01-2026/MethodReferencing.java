// public class MethodReferencing {

//     public static void main(String[] args) {

//         // creating Runnable using lambda expression
//         Runnable runnable = () -> {

//             // code executed by child thread
//             for (int i = 0; i < 5; i++) {
//                 System.out.println("Child thread");
//             }
//         };

//         // creating Thread object and passing Runnable
//         Thread thread = new Thread(runnable);

//         // setting name of child thread
//         thread.setName("MyThread 1");

//         // starting child thread
//         thread.start();

//         // code executed by main thread
//         for (int i = 0; i < 5; i++) {
//             System.out.println("Main thread");
//         }
//     }
// }





// method referencing and constructor referencing are alternatives of lambda
// method reference operator ::

public class MethodReferencing {

    // static method that will be executed by child thread
    public static void myTask() {

        // code for child thread
        for (int i = 0; i < 5; i++) {
            System.out.println("Child thread");
        }
    }

    public static void main(String[] args) {

        // running stage

        // earlier (using lambda)
        // Runnable runnable = () -> {
        //     for(int i=0;i<5;i++) {
        //         System.out.println("Child thread");
        //     }
        // };

        // using method reference instead of lambda
        // classname :: staticmethodname
        Runnable runnable = MethodReferencing::myTask;

        // creating Thread object
        Thread thread = new Thread(runnable);

        // setting thread name
        thread.setName("MyThread 1");

        // starting child thread
        thread.start();

        // code executed by main thread
        for (int i = 0; i < 5; i++) {
            System.out.println("Main thread");
        }
    }
}
