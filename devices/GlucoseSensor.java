package devices;

import java.util.Random;

public class GlucoseSensor extends Device {
    private Random random = new Random();
    
    public GlucoseSensor(double min, double max)
    {
        super(min, max);
    }
    @Override
    public double readValue() {
        // for testing purposes, we can generate random values
        int mode = random.nextInt(3);

        double value;

        if (mode == 0) {
            // hypo
            value = min - random.nextDouble() * 20;
        }
        else if (mode == 1) {
            // normal
            value = min + (max - min) * random.nextDouble();
        }
        else {
            // hyper
            value = max + random.nextDouble() * 40;
        }

        return Math.round(value * 10.0) / 10.0;
    }


}
