public class Main {
    public static void main(String[] args) {
        // --- INNOVATOR TESTİ ---
        Innovator innovator1 = new Innovator("Zeynal Zeynalov", "AI Projesi");
        Innovator innovator2 = new Innovator("Aysel Aliyeva", "Mobil App");

        innovator1.setYearsExperience(5);
        innovator2.setYearsExperience(0);

        System.out.println("=== INNOVATORLAR ===");
        System.out.println(innovator1.toString());
        System.out.println(innovator2.toString());
        innovator1.innovate();
        innovator2.innovate();

        System.out.println("\n=====================\n");

        // --- HEALER TESTİ ---
        Healer healer1 = new Healer("Murad Məmmədov", "Cərrah");
        Healer healer2 = new Healer("Nigar Əliyeva", "Terapevt");

        healer1.setPatientsTreated(10);
        healer2.setPatientsTreated(6);

        System.out.println("=== HEALERLƏR ===");
        System.out.println("Ad: " + healer1.getFullname() + " | Sahə: " + healer1.getSpecialty() + " | Xəstə sayı: " + healer1.getPatientsTreated());
        System.out.println("Ad: " + healer2.getFullname() + " | Sahə: " + healer2.getSpecialty() + " | Xəstə sayı: " + healer2.getPatientsTreated());
        healer1.treat();
        healer2.treat();

        System.out.println("\n=====================\n");

        // --- SPEEDSTER TESTİ ---
        Speedster speedster1 = new Speedster("Elnur Qasımov", "Red Falcon");
        Speedster speedster2 = new Speedster("Aynur Hüseynova", "Blue Thunder");

        speedster1.setMaxSpeed(220);
        speedster2.setMaxSpeed(100);

        System.out.println("=== SPEEDSTERLƏR ===");
        System.out.println(speedster1.toString());
        System.out.println(speedster2.toString());
        speedster1.race();
        speedster2.race();

        System.out.println("\n=====================\n");

        System.out.println("Proqram uğurla başa çatdı ✅");
    }
}
