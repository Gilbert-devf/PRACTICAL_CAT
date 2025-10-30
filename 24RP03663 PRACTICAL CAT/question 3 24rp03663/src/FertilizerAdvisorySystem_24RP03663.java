import java.util.ArrayList;
import java.util.List;

// --- 1. SoilAnalysis Class ---
class SoilAnalysis {
    private static final int MIN_NPK = 20;
    private static final int MAX_NPK = 100;

    private String farmerId;
    private String districtName;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;
    private String cropType;

    public SoilAnalysis(String farmerId, String districtName, double nitrogenLevel,
                        double phosphorusLevel, double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;
    }

    public boolean isBalanced() {
        return nitrogenLevel >= MIN_NPK && nitrogenLevel <= MAX_NPK &&
                phosphorusLevel >= MIN_NPK && phosphorusLevel <= MAX_NPK &&
                potassiumLevel >= MIN_NPK && potassiumLevel <= MAX_NPK;
    }

    public String calculateFertilizerNeeded() throws IllegalArgumentException {
        if (nitrogenLevel <= 0 || phosphorusLevel <= 0 || potassiumLevel <= 0) {
            throw new IllegalArgumentException("Invalid nutrient reading (N, P, K must be > 0)");
        }

        if (isBalanced()) {
            return "OPTIMAL - Maintenance fertilizer only";
        }

        StringBuilder deficient = new StringBuilder();
        StringBuilder excess = new StringBuilder();

        if (nitrogenLevel < MIN_NPK) deficient.append("Nitrogen");
        else if (nitrogenLevel > MAX_NPK) excess.append("Nitrogen");

        if (phosphorusLevel < MIN_NPK) {
            if (deficient.length() > 0) deficient.append(", ");
            deficient.append("Phosphorus");
        } else if (phosphorusLevel > MAX_NPK) {
            if (excess.length() > 0) excess.append(", ");
            excess.append("Phosphorus");
        }

        if (potassiumLevel < MIN_NPK) {
            if (deficient.length() > 0) deficient.append(", ");
            deficient.append("Potassium");
        } else if (potassiumLevel > MAX_NPK) {
            if (excess.length() > 0) excess.append(", ");
            excess.append("Potassium");
        }

        if (deficient.length() > 0 && excess.length() > 0) {
            return "MIXED - High application for [" + deficient + "], Reduce [" + excess + "]";
        } else if (deficient.length() > 0) {
            return "DEFICIENT - High application for [" + deficient + "]";
        } else if (excess.length() > 0) {
            return "EXCESS - Reduce [" + excess + "]";
        }

        return "Analysis inconclusive";
    }

    // Getter methods
    public String getFarmerId() { return farmerId; }
    public String getDistrictName() { return districtName; }
    public String getCropType() { return cropType; }
    public double getNitrogenLevel() { return nitrogenLevel; }
    public double getPhosphorusLevel() { return phosphorusLevel; }
    public double getPotassiumLevel() { return potassiumLevel; }
}

// --- 2. Fertilizer Advisory System ---
public class FertilizerAdvisorySystem_24RP03663 {

    public static void main(String[] args) {
        List<SoilAnalysis> samples = new ArrayList<>();

        // Sample data
        samples.add(new SoilAnalysis("F001", "Kicukiro", 30, 70, 90, "Maize"));   // Balanced
        samples.add(new SoilAnalysis("F002", "Ngoma", 10, 45, 80, "Beans"));      // Deficient N
        samples.add(new SoilAnalysis("F003", "Nyagatare", 110, 90, 40, "Rice"));  // Excess N
        samples.add(new SoilAnalysis("F004", "Gasabo", -5, 40, 60, "Maize"));     // Invalid N
        samples.add(new SoilAnalysis("F005", "Huye", 15, 15, 18, "Rice"));        // Highly deficient

        // Counters for summary
        int balanced = 0, deficient = 0, excess = 0, mixed = 0, invalid = 0;

        // Header
        System.out.println("==============================================================");
        System.out.println("              SOIL ANALYSIS & FERTILIZER ADVISORY             ");
        System.out.println("==============================================================");

        for (SoilAnalysis s : samples) {
            System.out.printf("\nFarmer ID : %s | District : %s | Crop : %s\n",
                    s.getFarmerId(), s.getDistrictName(), s.getCropType());
            System.out.printf("N: %.1f ppm | P: %.1f ppm | K: %.1f ppm\n",
                    s.getNitrogenLevel(), s.getPhosphorusLevel(), s.getPotassiumLevel());

            try {
                String rec = s.calculateFertilizerNeeded();
                System.out.println("Recommendation: " + rec);

                // Update summary
                if (rec.startsWith("OPTIMAL")) balanced++;
                else if (rec.startsWith("DEFICIENT")) deficient++;
                else if (rec.startsWith("EXCESS")) excess++;
                else if (rec.startsWith("MIXED")) mixed++;

            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
                invalid++;
            }

            System.out.println("--------------------------------------------------------------");
        }

        // Summary report
        System.out.println("\n======================= SUMMARY REPORT =======================");
        System.out.printf("Total Samples Processed : %d\n", samples.size());
        System.out.printf("Balanced Samples        : %d\n", balanced);
        System.out.printf("Deficient Samples       : %d\n", deficient);
        System.out.printf("Excess Samples          : %d\n", excess);
        System.out.printf("Mixed Samples           : %d\n", mixed);
        System.out.printf("Invalid Samples         : %d\n", invalid);
        System.out.println("==============================================================");
    }
}
