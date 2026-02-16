package za.ac.cput.main;

import za.ac.cput.graduatestudent.GraduateStudent;
import za.ac.cput.undergraduatestudent.UndergraduateStudent;

public class Main {
    public static void main(String[] args) {
        UndergraduateStudent ug = new UndergraduateStudent.Builder("1111", "Barry White")
                .setEmail("BarryWhite@mycput.ac.za")
                .setDepartment("Music")
                .setCreditHours(100)
                .setScholarshipAmount(100000)
                .build();

        GraduateStudent gg = new GraduateStudent.Builder("55555", "Micheal Jackson")
                .setEmail("MichealJackson@mycput.ac.za")
                .setDepartment("Music")
                .setIsResearchAssisstant(false)
                .setStipend(5000)
                .build();

        System.out.println("====CPUT Student Management System====");
        ug.displayStudentDetails();
        gg.displayStudentDetails();

    }
}
