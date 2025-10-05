
public class Speedster {


    private String fullname;
    private String teamName;
    private int maxSpeed;

    public void race() {
        System.out.println("surucu" + "  " + fullname + "  " + (teamName) + " " + maxSpeed + " km/saat sürətlə hereket edir! ");
    }

    public Speedster(String fullname, String teamName) {
        this.fullname = fullname;
        this.teamName = teamName;

    }

    public String getFullname() {
        return fullname;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        if (maxSpeed > 0) {
            this.maxSpeed = maxSpeed;
        }
        else {
            System.out.println("siz hereket etmirsiz");
        }
    }
    @Override
    public String toString() {
        return "Speedster{" +
                "fullname='" + fullname + '\'' +
                ", teamName='" + teamName + '\'' +
                ", maxSpeed=" + maxSpeed +
                '}';
    }
}







