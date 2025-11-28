public class Policy {
    private int policyNumber;
    private String providerName;
    private PolicyHolder policyHolder;
    private static int policyCount = 0;

    public Policy(int policyNumber, String providerName, PolicyHolder policyHolder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.policyHolder = policyHolder;
        policyCount++;
    }

    public double calculatePolicyPrice() {
        double price = 600;
        if (policyHolder.calculateBMI() > 35) price += (policyHolder.calculateBMI() - 35) * 20;
        if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker")) price += 100;
        return price;
    }

    public PolicyHolder getPolicyHolder() {
        return policyHolder;
    }

    public static int getPolicyCount() {
        return policyCount;
    }

    @Override
    public String toString() {
        return "Policy Number: " + policyNumber +
               "\nProvider Name: " + providerName +
               "\n" + policyHolder +
               "\nPolicy Price: $" + String.format("%.2f", calculatePolicyPrice());
    }
}
