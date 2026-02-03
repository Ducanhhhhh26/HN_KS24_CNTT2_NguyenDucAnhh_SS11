public class Student {
    private String id;
    private String name;
    private double score;

    public Student() {
        this.id = "SV000";
        this.name = "";
        this.score = 0.0;
    }

    public Student(String id, String name, double score) {
        setId(id);
        this.name = name == null ? "" : name.trim();
        setScore(score);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || !id.matches("SV\\d{3}")) {
            throw new IllegalArgumentException("ID must follow format SV### (e.g. SV001)");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name.trim();
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0.0 || score > 10.0) {
            throw new IllegalArgumentException("Score must be between 0 and 10");
        }
        this.score = score;
    }

    public String getRank() {
        if (score >= 8.0) return "Gioi";
        if (score >= 6.5) return "Kha";
        return "Trung Binh";
    }

    public String toString() {
        return String.format("Mã: %s, Tên: %s, Điểm: %.2f, Học lực: %s", id, name, score, getRank());
    }
}
