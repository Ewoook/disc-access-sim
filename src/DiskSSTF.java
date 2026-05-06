import java.util.List;

public class DiskSSTF extends DiskScheduler{

    public DiskSSTF(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
    {
        super(initialRequests, startPosition, maxCylinder);
    }

    @Override
    protected DiskRequest selectNextRequest()
    {
        if(requestQueue.isEmpty())
        {
            return null;
        }

        DiskRequest closestRequest = null;
        int minDistance = Integer.MAX_VALUE;

        for(DiskRequest req : requestQueue)
        {
            int distance = Math.abs(currentHeadPosition - req.getBlock());
            if(distance < minDistance)
            {
                minDistance = distance;
                closestRequest = req;
            }
        }

        if(closestRequest != null)
        {
            requestQueue.remove(closestRequest);
        }

        return closestRequest;
    }
}
