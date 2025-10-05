public class Healer {
    private String fullname;
    private String specialty;
    private int patientsTreated;

    public void treat() {
        System.out.println("DR" + " " + fullname + " " + (specialty) + " " + patientsTreated + " " + " nefer xesteni mualice edir ");
    }

    public Healer(String fullname, String specialty) {
        this.fullname = fullname;
        this.specialty = specialty;

    }

    public String getFullname() {
        return fullname;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getPatientsTreated() {
        return patientsTreated;
    }

    public void setPatientsTreated(int patientsTreated) {
        if (patientsTreated > 0) {
            this.patientsTreated = patientsTreated;

        } else {
            System.out.println("xestelerin sayi enaz 1 nefer olmalidir");
        }
    }


}

