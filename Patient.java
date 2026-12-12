//680610848 Apiwit Autchariinsee

public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height; //centimeters
    private double weight; //kilograms

    //Start editing
    private String bloodGroup;
    private String phoneNumber;


    public Patient() {
        this(999, "Unknown", 2026, 260, 60, "A", "123-456-7890");
    }

    // รองรับการสร้าง Patient แบบ Lab แรกที่ส่งข้อมูล 5 ค่า
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    private boolean isValidName(String name){//check length of name less than or equal 30 characters
        return (name.length() <= 30);
    }
    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        //if this method has received parameters using this method
        this.id = id;

        if(isValidName(name)){ //check length of name more than 30 characters
            this.name = name;
        } else{
            this.name = "Unknown";
        }

        if (birthYear > 0 && birthYear <= 2026) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000;
        }

        if (30 <= height && height <= 300) { // average Thai height 30-300cm
            this.height = height;
        }else{
            this.height = 160;
        }

        if (0.5 <= weight && weight <= 500) { // Thai weight range 0.5-500kg
            this.weight = weight;
        }else{
            this.weight = 60; // average Thai weight
        }

        if (bloodGroup != null && (bloodGroup.equals("A") || bloodGroup.equals("B") || bloodGroup.equals("AB") || bloodGroup.equals("O"))) { //Accept only A or B or AB or O
            this.bloodGroup = bloodGroup;
        } else {
            this.bloodGroup = "Unknown";
        }

        if (phoneNumber != null && !phoneNumber.isEmpty()) { //Don't receive this ""
            this.phoneNumber = phoneNumber;
        } else {
            this.phoneNumber = "Unknown";
        }


    }



    //getter method
    public int getId(){
        return id;
    }
    public String getName() {
        return name;
    }
    public int getBirthYear() {
        return birthYear;
    }
    public double getHeight() {
        return height;
    }
    public double getWeight() {
        return weight;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }






    public double getAge(int currentYear){
        //verify currentYear
        if(currentYear > 2000){ //assumption is that the system is used after 2000
            return currentYear - birthYear;
        }else{
            return -1;// id below -1 will be marked "high attention"
        }
    }

    public String getDetails(int currentYear) {
        //Display message
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }

    public double getBMI(){
        double heightMeter = height / 100;
        double BMI = weight / (heightMeter*heightMeter);
        return BMI;
    }



}
