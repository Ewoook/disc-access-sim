import java.util.List;

public class DiskCSCAN extends DiskScheduler{

    public DiskCSCAN(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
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

        DiskRequest closest = null;
        int minDistance = Integer.MAX_VALUE;

        for(DiskRequest req : requestQueue)
        {
            int reqPos = req.getBlock();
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

        if(closest == null)
        {
            for(DiskRequest req : requestQueue)
            {
                int reqPos = req.getBlock();
                if(reqPos < minDistance)
                {
                    minDistance = reqPos;
                    closest = req;
                }
            }

            if(closest != null)
            {
                int jumpDistance = Math.abs(MAX_CYLINDER - currentHeadPosition) + minDistance;
                int baseClassDistance = Math.abs(currentHeadPosition - minDistance);
                totalHeadMovement += (jumpDistance - baseClassDistance);
            }
        }

        if(closest != null)
        {
            requestQueue.remove(closest);
        }

        return closest;
    }

}
