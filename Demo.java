import java.io.*;
import java.util.*;

public class Demo {
    public static void main(String[] args) throws IOException {

        ArrayList<Policy> policyList = new ArrayList<>();

        File file = new File("PolicyInformation.txt");
        Scanner inputFile = new Scanner(file);

        while (inputFile.hasNext()) {
            int policyNumber = Integer.parseInt(inputFile.nextLine());
            String providerName = inputFile.nextLine();
            String firstName = inputFile.nextLine();
            String lastName = inputFile.nextLine();
            int age = Integer.parseInt(inputFile.nextLine());
            String smokingStatus = inputFile.nextLine();
            double height = Double.parseDouble(inputFile.nextLine());
            double weight = Double.parseDouble(inputFile.nextLine());

            if (inputFile.hasNextLine()) {
                inputFile.nextLine();
            }

            Policy p = new Policy(policyNumber, providerName, firstName,
                                  lastName, age, smokingStatus, height, weight);

            policyList.add(p);
        }

        inputFile.close();

        int smokers = 0;
        int nonSmokers = 0;

        for (Policy p : policyList) {
            System.out.println("Policy Number: " + p.getPolicyNumber());
            System.out.println("Provider Name: " + p.getProviderName());
            System.out.println("Policyholder's First Name: " + p.getPolicyHolderFirstName());
            System.out.println("Policyholder's Last Name: " + p.getPolicyHolderLastName());
            System.out.println("Policyholder's Age: " + p.getPolicyHolderAge());
            System.out.println("Policyholder's Smoking Status (smoker/non-smoker): " + p.getSmokingStatus());
            System.out.println("Policyholder's Height: " + p.getHeight() + " inches");
            System.out.println("Policyholder's Weight: " + p.getWeight() + " pounds");
            System.out.printf("Policyholder's BMI: %.2f\n", p.calculateBMI());
            System.out.printf("Policy Price: %.2f\n\n", p.calculatePolicyPrice());

            if (p.getSmokingStatus().equalsIgnoreCase("smoker")) {
                smokers++;
            } else {
                nonSmokers++;
            }
        }

        System.out.println("The number of policies with a smoker is: " + smokers);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokers);
    }
}
