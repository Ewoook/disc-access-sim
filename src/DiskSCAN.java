import java.util.List;

public class DiskSCAN extends DiskScheduler{

    private boolean movingUp;

    public DiskSCAN(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
    {
        super(initialRequests, startPosition, maxCylinder);
        this.movingUp = true;
    }

    @Override
    protected DiskRequest selectNextRequest()
    {
        if(requestQueue.isEmpty())
        {
            return null;
        }

        DiskRequest bestRequest = findNextInCurrentDirection();

        if (bestRequest == null) {
            movingUp = !movingUp;
            bestRequest = findNextInCurrentDirection();       }

        if (bestRequest != null) {
            requestQueue.remove(bestRequest);
        }

        return bestRequest;
    }

    private DiskRequest findNextInCurrentDirection()
    {
        DiskRequest closest = null;
        int minDistance = Integer.MAX_VALUE;

        for(DiskRequest req : requestQueue)
        {
            int reqPos = req.getBlock();
            if(movingUp)
            {
                if(reqPos >= currentHeadPosition)
                {
                    int distance = reqPos - currentHeadPosition;
                    if(distance < minDistance)
                    {
                        minDistance = distance;
                        closest = req;
                    }
                }
            }
            else if(reqPos <= currentHeadPosition)
            {
                int distance = currentHeadPosition - reqPos;
                if(distance < minDistance)
                {
                    minDistance = distance;
                    closest = req;
                }
            }
        }

        return closest;
    }

}
