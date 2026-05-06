import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class DiskScheduler {
   protected List<DiskRequest> pendingRequests;
   protected List<DiskRequest> requestQueue;
   protected List<DiskRequest> completedRequests;

    protected int currentTime;
    protected int currentHeadPosition;
    protected int totalHeadMovement;
    protected int MAX_CYLINDER;

    public DiskScheduler(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
    {
        this.pendingRequests = new ArrayList<>();
        for(DiskRequest req : initialRequests)
        {
            this.pendingRequests.add(new DiskRequest(req));
        }

        this.requestQueue = new ArrayList<>();
        this.completedRequests = new ArrayList<>();

        this.currentTime = 0;
        this.currentHeadPosition = startPosition;
        this.totalHeadMovement = 0;
        this.MAX_CYLINDER = maxCylinder;
    }

    protected abstract DiskRequest selectNextRequest();

    public void runSimulation()
    {
        while(!pendingRequests.isEmpty() || !requestQueue.isEmpty())
        {
            Iterator<DiskRequest> iterator = pendingRequests.iterator();
            while (iterator.hasNext())
            {
                DiskRequest req = iterator.next();
                if(req.getArrivalTime() <= currentTime)
                {
                    requestQueue.add(req);
                    iterator.remove();
                }
            }

            if(!requestQueue.isEmpty())
            {
                DiskRequest nextRequest = selectNextRequest();

                if(nextRequest != null)
                {
                    int reqPosition = nextRequest.getBlock();
                    int temp = Math.abs(currentHeadPosition - reqPosition);
                    totalHeadMovement+=temp;

                    currentHeadPosition = reqPosition;
                    currentTime+= temp;
                    completedRequests.add(nextRequest);
                }
            }
            else
            {
                currentTime++;
            }
        }
    }
    public int getTotalHeadMovement()
    {
        return  totalHeadMovement;
    }

}
