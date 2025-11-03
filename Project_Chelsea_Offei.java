import java.util.Scanner;

public class Project_Chelsea_Offei {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the Policy Number: ");
        int policyNumber = input.nextInt();
        input.nextLine(); 

        System.out.print("Enter the Provider Name: ");
        String providerName = input.nextLine();

        System.out.print("Enter the Policyholder’s First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter the Policyholder’s Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter the Policyholder’s Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Enter the Policyholder’s Smoking Status (smoker/non-smoker): ");
        String smokingStatus = input.nextLine();

        System.out.print("Enter the Policyholder’s Height (in inches): ");
        double height = input.nextDouble();

        System.out.print("Enter the Policyholder’s Weight (in pounds): ");
        double weight = input.nextDouble();

        
        Policy policy = new Policy(policyNumber, providerName, firstName, lastName, age, smokingStatus, height, weight);

        
        System.out.println("\nPolicy Information:");
        System.out.println("Policy Number: " + policy.getPolicyNumber());
        System.out.println("Provider Name: " + policy.getProviderName());
        System.out.println("Policyholder’s Name: " + policy.getPolicyHolderFirstName() + " " + policy.getPolicyHolderLastName());
        System.out.println("Policyholder’s Age: " + policy.getPolicyHolderAge());
        System.out.println("Smoking Status: " + policy.getSmokingStatus());
        System.out.println("Height: " + policy.getHeight() + " inches");
        System.out.println("Weight: " + policy.getWeight() + " pounds");

        System.out.printf("BMI: %.2f\n", policy.calculateBMI());
        System.out.printf("Policy Price: $%.2f\n", policy.calculatePolicyPrice());

        input.close();
    }
}
