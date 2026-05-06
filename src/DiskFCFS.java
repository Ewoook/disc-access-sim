import java.util.List;

public class DiskFCFS extends  DiskScheduler{

    public DiskFCFS(List<DiskRequest> initialRequests, int startPosition, int maxCylinder)
    {
        super(initialRequests, startPosition, maxCylinder);
    }

    @Override
    protected DiskRequest selectNextRequest()
    {
        if(!requestQueue.isEmpty())
        {
            return requestQueue.remove(0);
        }
        return null;
    }
}
