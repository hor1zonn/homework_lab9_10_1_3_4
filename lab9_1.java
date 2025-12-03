class ExceptionGenerator {
    
    public static void generateNullPointerException() {
        String str = null;
        System.out.println(str.length()); 
    }
}

class Main {
    
    public static void main(String[] args) {
        try {
            ExceptionGenerator.generateNullPointerException();
            
        } catch (NullPointerException e) {
            System.out.println("ERROR!");
            System.out.println("u got exception NullPointerException");
            System.out.println("An attempt was made to access a method on an object with a null value");
            
            System.out.println("Result of toString():");
            System.out.println(e.toString());
            System.out.println();

            System.out.println("call stack (printStackTrace()):");
            e.printStackTrace();
        }
    }
}