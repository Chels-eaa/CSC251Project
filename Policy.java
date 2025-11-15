/**
 * The Policy class stores information about an insurance policy and
 * calculates values such as BMI and policy price.
 */
public class Policy {

    private int policyNumber;
    private String providerName;
    private String policyHolderFirstName;
    private String policyHolderLastName;
    private int policyHolderAge;
    private String smokingStatus; 
    private double height; 
    private double weight; 

    /**
     * Default constructor that initializes all fields to default values.
     */
    public Policy() {
        policyNumber = 0;
        providerName = "";
        policyHolderFirstName = "";
        policyHolderLastName = "";
        policyHolderAge = 0;
        smokingStatus = "non-smoker";
        height = 0.0;
        weight = 0.0;
    }

    /**
     * Constructs a Policy object using the provided information.
     *
     * @param policyNumber the policy number
     * @param providerName the insurance provider name
     * @param firstName the policyholder's first name
     * @param lastName the policyholder's last name
     * @param age the policyholder's age
     * @param smokingStatus "smoker" or "non-smoker"
     * @param height the policyholder's height in inches
     * @param weight the policyholder's weight in pounds
     */
    public Policy(int policyNumber, String providerName, String firstName, String lastName,
                  int age, String smokingStatus, double height, double weight) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.policyHolderFirstName = firstName;
        this.policyHolderLastName = lastName;
        this.policyHolderAge = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    /**
     * Gets the policy number.
     * @return the policy number
     */
    public int getPolicyNumber() { return policyNumber; }

    /**
     * Sets the policy number.
     * @param policyNumber the policy number to set
     */
    public void setPolicyNumber(int policyNumber) { this.policyNumber = policyNumber; }

    /**
     * Gets the provider name.
     * @return the provider name
     */
    public String getProviderName() { return providerName; }

    /**
     * Sets the provider name.
     * @param providerName the provider name to set
     */
    public void setProviderName(String providerName) { this.providerName = providerName; }

    /**
     * Gets the policyholder's first name.
     * @return the policyholder's first name
     */
    public String getPolicyHolderFirstName() { return policyHolderFirstName; }

    /**
     * Sets the policyholder's first name.
     * @param firstName the first name to set
     */
    public void setPolicyHolderFirstName(String firstName) { this.policyHolderFirstName = firstName; }

    /**
     * Gets the policyholder's last name.
     * @return the policyholder's last name
     */
    public String getPolicyHolderLastName() { return policyHolderLastName; }

    /**
     * Sets the policyholder's last name.
     * @param lastName the last name to set
     */
    public void setPolicyHolderLastName(String lastName) { this.policyHolderLastName = lastName; }

    /**
     * Gets the policyholder's age.
     * @return the policyholder's age
     */
    public int getPolicyHolderAge() { return policyHolderAge; }

    /**
     * Sets the policyholder's age.
     * @param age the age to set
     */
    public void setPolicyHolderAge(int age) { this.policyHolderAge = age; }

    /**
     * Gets the smoking status of the policyholder.
     * @return "smoker" or "non-smoker"
     */
    public String getSmokingStatus() { return smokingStatus; }

    /**
     * Sets the smoking status of the policyholder.
     * @param smokingStatus "smoker" or "non-smoker"
     */
    public void setSmokingStatus(String smokingStatus) { this.smokingStatus = smokingStatus; }

    /**
     * Gets the policyholder's height in inches.
     * @return height in inches
     */
    public double getHeight() { return height; }

    /**
     * Sets the policyholder's height.
     * @param height the height in inches
     */
    public void setHeight(double height) { this.height = height; }

    /**
     * Gets the policyholder's weight in pounds.
     * @return the weight in pounds
     */
    public double getWeight() { return weight; }

    /**
     * Sets the policyholder's weight.
     * @param weight the weight in pounds
     */
    public void setWeight(double weight) { this.weight = weight; }

    /**
     * Calculates the Body Mass Index (BMI).
     *
     * @return the calculated BMI value
     */
    public double calculateBMI() {
        if (height == 0) return 0;
        return (weight * 703) / (height * height);
    }

    /**
     * Calculates the price of the policy based on
     * age, smoking status, and BMI.
     *
     * @return the calculated policy price
     */
    public double calculatePolicyPrice() {
        double price = 600.0;

        if (policyHolderAge > 50) {
            price += 75.0;
        }

        if (smokingStatus.equalsIgnoreCase("smoker")) {
            price += 100.0;
        }

        double bmi = calculateBMI();
        if (bmi > 35) {
            price += (bmi - 35) * 20;
        }

        return price;
    }
}

