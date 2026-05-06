import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Generator {
    int amount;
    int maxCylinder;
    int startPosition;
    int maxArrivalTime;
    double realTimeProbability;

    public Generator(int amount, int maxCylinder, int startPosition, int maxArrivalTime, double realTimeProbability)
    {
        this.amount = amount;
        this.maxCylinder = maxCylinder;
        this.startPosition = startPosition;
        this.maxArrivalTime = maxArrivalTime;
        this.realTimeProbability = realTimeProbability;
    }

    public List<DiskRequest> generateRequests()
    {
        List<DiskRequest> list = new ArrayList<>();
        Random rand = new Random();

        for(int i = 0; i < amount; i++)
        {
            String id = "R" + (i + 1);
            int arrivalTime = rand.nextInt(maxArrivalTime);

            int block = rand.nextInt(maxCylinder) + 1;

            boolean isRealTime = rand.nextDouble() < realTimeProbability;

            int deadline = 0;
            if(isRealTime)
            {
                int baseTravel = Math.abs(startPosition - block);
                deadline = arrivalTime + baseTravel + rand.nextInt(50) + 20;
            }

            list.add(new DiskRequest(id, block, arrivalTime, deadline, isRealTime));
        }

        return list;
    }

}
