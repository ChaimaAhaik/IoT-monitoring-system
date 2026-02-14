package devices;

public abstract class Device {
    private static int nextId = 1;
    protected final int id;
    protected final double min;
    protected final double max;


    public Device(double min, double max)
    {
        this.id = nextId++;
        this.min = min;
        this.max = max;
    }

    public int getId() {
        return this.id;
    }

    public double getMin() {
        return this.min;
    }

    public double getMax() {
        return this.max;
    }

    public abstract double readValue();
}