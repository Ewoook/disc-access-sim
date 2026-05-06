import java.util.List;

public class DiskFDSCAN extends DiskScheduler{

    public DiskFDSCAN(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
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

        DiskRequest mainTarget = null;
        int earliestFeasibleDeadline = Integer.MAX_VALUE;

        for(DiskRequest req : requestQueue)
        {
            if(req.isRealTime())
            {
                int travelTime = Math.abs(currentHeadPosition - req.getBlock());

                if(currentTime + travelTime <= req.getDeadline())
                {
                    if(req.getDeadline() < earliestFeasibleDeadline)
                    {
                        earliestFeasibleDeadline = req.getDeadline();
                        mainTarget = req;
                    }
                }

            }
        }

        if(mainTarget != null)
        {
            DiskRequest stepTarget = mainTarget;
            int minDistance = Math.abs(currentHeadPosition - mainTarget.getBlock());

            for(DiskRequest req : requestQueue)
            {
                int reqPos = req.getBlock();
                int mainPos = mainTarget.getBlock();

                int mainDistance = Math.abs(currentHeadPosition - mainPos);

                if(mainPos > currentHeadPosition)
                {
                    if(reqPos > currentHeadPosition && reqPos < mainPos)
                    {
                        int reqDistance = reqPos - currentHeadPosition;
                        if(reqDistance < minDistance)
                        {
                            stepTarget = req;
                            minDistance = reqDistance;
                        }
                    }

                }
                else if(reqPos < currentHeadPosition && reqPos > mainPos)
                {
                    int reqDistance = currentHeadPosition - reqPos;
                    if(reqDistance < minDistance)
                    {
                        stepTarget = req;
                        minDistance = reqDistance;
                    }
                }
            }

            requestQueue.remove(stepTarget);
            return stepTarget;

        }

        DiskRequest fallback = null;
        int minFallbackDist = Integer.MAX_VALUE;
        for(DiskRequest req : requestQueue)
        {
            int dist = Math.abs(currentHeadPosition - req.getBlock());
            if(dist < minFallbackDist)
            {
                minFallbackDist = dist;
                fallback = req;
            }
        }

        requestQueue.remove(fallback);
        return fallback;
    }
}
