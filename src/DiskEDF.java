import java.util.List;

public class DiskEDF extends DiskScheduler{

    public DiskEDF(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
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

        DiskRequest bestRealTimeReq = null;
        int earliestDeadline = Integer.MAX_VALUE;

        for(DiskRequest req : requestQueue)
        {
            if(req.isRealTime())
            {
                int reqDeadline = req.getDeadline();
                if(reqDeadline < earliestDeadline)
                {
                    earliestDeadline = reqDeadline;
                    bestRealTimeReq = req;
                }
            }
        }

        if(bestRealTimeReq != null)
        {
           requestQueue.remove(bestRealTimeReq);
           return bestRealTimeReq;
        }

        DiskRequest fallbackReq = null;
        int minDistance = Integer.MAX_VALUE;

        for (DiskRequest req : requestQueue) {
            int distance = Math.abs(currentHeadPosition - req.getBlock());
            if (distance < minDistance) {
                minDistance = distance;
                fallbackReq = req;
            }
        }

        if (fallbackReq != null) {
            requestQueue.remove(fallbackReq);
        }

        return fallbackReq;
    }
}
