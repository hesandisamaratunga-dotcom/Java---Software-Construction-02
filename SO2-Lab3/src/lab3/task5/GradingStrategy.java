package lab3.task5;

public interface GradingStrategy {
    String convert(double percent);     // 0..100 -> grade text
    String name();
}

class GermanGrading implements GradingStrategy {
    public String convert(double p) {
        if (p >= 90) return "1.0"; if (p >= 80) return "2.0";
        if (p >= 70) return "3.0"; if (p >= 50) return "4.0";
        return "5.0";
    }
    public String name() { return "German (1.0-5.0)"; }
}

class EctsGrading implements GradingStrategy {
    public String convert(double p) {
        if (p >= 90) return "A"; if (p >= 80) return "B"; if (p >= 70) return "C";
        if (p >= 60) return "D"; if (p >= 50) return "E"; return "F";
    }
    public String name() { return "ECTS (A-F)"; }
}

class PassFailGrading implements GradingStrategy {
    public String convert(double p) { return p >= 50 ? "Pass" : "Fail"; }
    public String name() { return "Pass/Fail"; }
}
