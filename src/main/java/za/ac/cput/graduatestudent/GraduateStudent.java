package za.ac.cput.graduatestudent;

import za.ac.cput.student.Student;
import za.ac.cput.undergraduatestudent.UndergraduateStudent;

public class GraduateStudent extends Student {
    private boolean isResearchAssisstant;
    private double stipend;

    private GraduateStudent (Builder builder){
        this.studentId= builder.studentId;
        this.name=builder.name;
        this.department = builder.department;
        this.email = builder.email;
        this.isResearchAssisstant = builder.isResearchAssisstant;
        this.stipend = builder.stipend;
    }
    @Override
    public double calculateTuition() {
        double beginFee= 4000;
        return isResearchAssisstant ? beginFee - stipend : beginFee;
        //once again I made this up as I was confused on what the calculation should look like as it was not specified
    }

    @Override
    public String getStudentType() {
        return "Graduate";
    }

    @Override
    public void displayStudentDetails() {
        System.out.println("Type: " + getStudentType());
        System.out.println("ID: " + studentId + " Name: " + name + "(Research Assisstant: " + isResearchAssisstant+ ")");
        System.out.println("Final Tuition: $" + calculateTuition());
        System.out.println("----------------------------------------");
    }

    public static class Builder{
        private String studentId;
        private String name;
        private String email;
        private String department;
        private boolean isResearchAssisstant;
        private double stipend;

        public Builder(String studentId, String name){
            this.studentId=studentId;
            this.name=name;
        }


        public GraduateStudent.Builder setDepartment(String department) {
            this.department = department;
            return this;
        }

        public GraduateStudent.Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public GraduateStudent.Builder setIsResearchAssisstant(boolean isResearchAssisstant) {
            this.isResearchAssisstant = isResearchAssisstant;
            return this;
        }

        public GraduateStudent.Builder setStipend(double stipend) {
            this.stipend = stipend;
            return this;
        }

        public GraduateStudent build(){
            return new GraduateStudent(this);
        }
    }
}
