public class Data {
    private double min;
    private double max;
    private boolean rand;

    public Data(double min, double max, boolean rand) {
        this.min = min;
        this.max = max;
        this.rand = rand;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public boolean isRand() {
        return rand;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public void setMax(double max) {
        this.max = max;
    }

    public void setRand(boolean rand) {
        this.rand = rand;
    }

    @Override
    public String toString() {
        return String.format("Data[min=%.2f, max=%.2f, rand=%b]", min, max, rand);
    }
}