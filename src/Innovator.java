
public class Innovator {
    private String fullname;
    private String currentProject;
    private int yearsExperience;

    public void innovate() {
        System.out.println(fullname + "  " + currentProject + "   uzerinde yenilik edir! ");
    }

    public Innovator(String fullname, String currentProject) {
        this.fullname = fullname;
        this.currentProject = currentProject;
    }

    public String getFullname() {
        return fullname;
    }

    public String getCurrentProject() {
        return currentProject;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public void setYearsExperience(int yearsExperience) {
        this.yearsExperience = yearsExperience;
        if (yearsExperience > 0) {
            this.yearsExperience = yearsExperience;

        } else {
            System.out.println("en az 1il is tecrubeniz olmalidir");

        }

    }

    @Override
    public String toString() {
        return "Innovator{" +
                "fullname='" + fullname + '\'' +
                ", currentProject='" + currentProject + '\'' +
                ", yearsExperience=" + yearsExperience +
                '}';
    }
}






