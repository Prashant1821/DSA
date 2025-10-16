package Practice;



public class Result {
    private String name;
    private Integer score;
    private Long timeTaken;

    public Result() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Long getTimeTaken() {
        return timeTaken;
    }

    public void setTimeTaken(Long timeTaken) {
        this.timeTaken = timeTaken;
    }

    public Result(String name, Integer score, Long timeTaken) {
        this.name = name;
        this.score = score;
        this.timeTaken = timeTaken;
    }



}
