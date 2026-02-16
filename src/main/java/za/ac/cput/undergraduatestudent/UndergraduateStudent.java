package za.ac.cput.undergraduatestudent;

import za.ac.cput.student.Student;

public class UndergraduateStudent extends Student {
    private int creditHours;
    private double scholarshipAmount;

    private UndergraduateStudent(Builder builder){
        this.studentId= builder.studentId;
        this.name=builder.name;
        this.department = builder.department;
        this.email = builder.email;
        this.creditHours = builder.creditHours;
        this.scholarshipAmount = builder.scholarshipAmount;

    }

    @Override
    public double calculateTuition() {
        double ratePerCredit = 300.00;
        return(this.creditHours * ratePerCredit) - this.scholarshipAmount;
        //was not sure if we had to come up with a calculation as it is not specified in document so I came up with the above
    }

    @Override
    public String getStudentType() {
        return "Undergraduate Student";
    }

    @Override
    public void displayStudentDetails() {
        System.out.println("Type: " + getStudentType());
        System.out.println("ID: " + studentId + " Name: " + name);
        System.out.println("Tuition: $" + calculateTuition());
        System.out.println("----------------------------------------");
    }

    public static class Builder{
        private String studentId;
        private String name;
        private String email;
        private String department;
        private int creditHours;
        private double scholarshipAmount;

        public Builder(String studentId, String name){
            this.studentId=studentId;
            this.name=name;
        }


        public Builder setDepartment(String department) {
            this.department = department;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setCreditHours(int creditHours) {
            this.creditHours = creditHours;
            return this;
        }

        public Builder setScholarshipAmount(double scholarshipAmount) {
            this.scholarshipAmount = scholarshipAmount;
            return this;
        }

        public UndergraduateStudent build(){
            return new UndergraduateStudent(this);
        }
    }
}
