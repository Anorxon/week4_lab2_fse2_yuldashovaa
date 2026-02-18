import java.util.Scanner; 

public class Main {
    public static void main(String[] args) {
        //problem1
        LibraryBook book = new LibraryBook("New World", "Arthur Konan Doyl", 600);
        LibraryBook book1 = new LibraryBook("My Crown", "Gulsum", -109);
        System.out.println(book);
        System.out.println(book1);
        System.out.println("Is the first book thick? " + book.isThick());

        //problem2
        Sensor[] sensors = new Sensor[5]; 
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < sensors.length; i++) {
            System.out.print("Enter location for sensor " + (i + 1) + ": ");
            String loc = input.nextLine();           
            System.out.print("Enter temperature reading for " + loc + ": ");
            double temp = input.nextDouble();
            input.nextLine(); 
            sensors[i] = new Sensor(loc, temp);
        }
        double sum = 0;
        for (Sensor s : sensors) {
            sum += s.getReading();

        //problem3
        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();
        userA.walk(5000);
        userB.walk(3500);
        System.out.println("User A Individual Steps: " + userA.getIndividualSteps());
        System.out.println("User B Individual Steps: " + userB.getIndividualSteps());
        System.out.println("Shared Global Total (totalStepsAllUsers): " + StepCounter.totalStepsAllUsers);
        System.out.println("\n--- User A walks 2000 more steps ---");
        userA.walk(2000);
        System.out.println("User A New Individual Total: " + userA.getIndividualSteps());
        System.out.println("Updated Shared Global Total: " + StepCounter.totalStepsAllUsers);
        StepCounter.resetGlobalSteps();
        System.out.println("\nGlobal steps have been reset to: " + StepCounter.totalStepsAllUsers);

        //problem4
        MathTool tool = new MathTool();
        StopWatch timer = new StopWatch();
        int iterations = 1000000;
        int number = 20;
        timer.start();
        for (int i = 0; i < iterations; i++) {
            tool.factorialRecursive(number);
        }
        timer.stop();
        System.out.println("Recursive Total Time: " + timer.getElapsedTime() + " ms");
        timer.start();
        for (int i = 0; i < iterations; i++) {
            tool.factorialIterative(number);
        }
        timer.stop();
        System.out.println("Iterative Total Time: " + timer.getElapsedTime() + " ms");
    }
}

class LibraryBook {//problem1
    private String bookTitle;
    private String bookAuthor;
    private int numberPages;

    public LibraryBook(String bookTitle, String bookAuthor, int numberPages) {
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        if (numberPages > 0) {
            this.numberPages = numberPages;
        } else {
            this.numberPages = 1; 
        }
    }
    public boolean isThick() {
        return numberPages > 500;
    }
    public String toString() {
        return "Book: " + bookTitle + " by " + bookAuthor + " (" + numberPages + " pages)";
    }
    public String getBookTitle() { 
        return bookTitle; 
    }
    public String getBookAuthor() { 
        return bookAuthor; 
    }
    public int getNumberPages() {
        return numberPages; 
    }
    public void setBookTitle(String bookTitle) { 
        this.bookTitle = bookTitle; 
    }
    public void setBookAuthor(String bookAuthor) { 
        this.bookAuthor = bookAuthor; 
    }
    public void setNumberPages(int numberPages) {
        if (numberPages > 0) {
            this.numberPages = numberPages;
        }
    }
}

class Sensor {//problem2
    private String location;
    private double reading;

    public Sensor(String location, double reading) {
        this.location = location;
        if (reading < -50.0 || reading > 50.0) {
            this.reading = 0.0;
        } else {
            this.reading = reading;
        }
    }

    public double getReading() {
        return reading;
    }
}

class StepCounter {//problem3
    public static int totalStepsAllUsers = 0;
    private int individualSteps = 0;
    public void walk(int steps) {
        this.individualSteps += steps;
        totalStepsAllUsers += steps; 
    }
    public static void resetGlobalSteps() {
        totalStepsAllUsers = 0;
    }
    public int getIndividualSteps() {
        return individualSteps;
    }
}

class MathTool {//problem4
    public long factorialRecursive(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }
    public long factorialIterative(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

class StopWatch {//problem4
    private long startTime;
    private long endTime;

    public void start() {
        this.startTime = System.currentTimeMillis();
    }

    public void stop() {
        this.endTime = System.currentTimeMillis();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }
}
