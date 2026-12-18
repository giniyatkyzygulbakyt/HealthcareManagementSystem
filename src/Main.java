public class Main {
    public static void main(String[] args) {
        Patient patient1 = new Patient("Amina", 20, "Flu");
        Patient patient2 = new Patient("Arman", 32, "Bronchitis");

        MedicalProfessional doctor1 = new MedicalProfessional("Dana", "Therapist", 5);
        MedicalProfessional doctor2 = new MedicalProfessional("Alina", "Cardiologist", 10);

        Hospital hospital1 = new Hospital("City Hospital", "Astana", 150);
        Hospital hospital2 = new Hospital("Central Hospital", "Almaty", 200);

        patient1.setDiagnosis("Recovered");
        doctor1.setExperience(6);
        hospital1.setNumberOfBeds(180);

        System.out.println("Patients:");
        patient1.printInfo();
        System.out.println();
        patient2.printInfo();

        System.out.println("\nMedical professionals:");
        doctor1.printInfo();
        System.out.println();
        doctor2.printInfo();

        System.out.println("\nHospitals:");
        hospital1.printInfo();
        System.out.println();
        hospital2.printInfo();

        System.out.println("\nComparison:");

        if (patient1.getAge() > patient2.getAge()) {
            System.out.println(patient1.getName() + " is older.");
        } else if (patient1.getAge() < patient2.getAge()) {
            System.out.println(patient2.getName() + " is older.");
        } else {
            System.out.println("Both patients are the same age.");
        }

        if (doctor1.getExperience() > doctor2.getExperience()) {
            System.out.println(doctor1.getName() + " has more experience.");
        } else if (doctor1.getExperience() < doctor2.getExperience()) {
            System.out.println(doctor2.getName() + " has more experience.");
        } else {
            System.out.println("Both doctors have the same experience.");
        }

        if (hospital1.getNumberOfBeds() > hospital2.getNumberOfBeds()) {
            System.out.println(hospital1.getName() + " has more beds.");
        } else if (hospital1.getNumberOfBeds() < hospital2.getNumberOfBeds()) {
            System.out.println(hospital2.getName() + " has more beds.");
        } else {
            System.out.println("Both hospitals have the same number of beds.");
        }
    }
}
