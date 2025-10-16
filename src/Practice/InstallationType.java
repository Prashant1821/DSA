package Practice;

public class InstallationType {
    private String id;
    private String speed;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSpeed() {
        return speed;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }

    public InstallationType(String id, String speed) {
        this.id = id;
        this.speed = speed;
    }
}
