import java.util.Scanner;
class IneligibleInternException extends Exception{
    public IneligibleInternException(String message) {
        super(message);
    }
}

class Intern{
    String name;
    int age;
    boolean hasRecomendation;
    public Intern(String name, int age, boolean hasRecomendation){
        this.name = name;
        this.age = age;
        this.hasRecomendation = hasRecomendation;
    }

    public void checkEligibility() throws IneligibleInternException {
        if (age<18 || !hasRecomendation){
            throw new IneligibleInternException("Intern is not eligible for registration.");
        }
        System.out.println("Intern" +name+ "is eligible for registration.");

    }
}

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter intern name: ");
        String name = sc.nextLine();

        System.out.println("Enter intern age: ");
        int age = sc.nextInt();

        System.out.println("Does the intern have a recommendation? (true/false):");
        boolean hasRecomendation = sc.nextBoolean();

        Intern intern = new Intern(name, age, hasRecomendation);

        try {
            intern.checkEligibility();
        } catch (IneligibleInternException e) {
            System.out.println("registration failed! " + e.getMessage());
        }
    }
}