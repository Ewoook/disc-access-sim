public class DiskRequest {
    private String id;
    private int block;
    private int arrivalTime;
    private int deadline;
    private boolean isRealTime;

    public DiskRequest(String id, int block,int arrivalTime, int deadline, boolean isRealTime)
    {
        this.id = id;
        this.block = block;
        this.arrivalTime = arrivalTime;
        this.deadline = deadline;
        this.isRealTime = isRealTime;
    }

    public DiskRequest(DiskRequest other)
    {
        this.id = other.id;
        this.block = other.block;
        this.arrivalTime = other.arrivalTime;
        this.deadline = other.deadline;
        this.isRealTime = other.isRealTime;
    }

    public boolean isRealTime() {
        return isRealTime;
    }

    public void setRealTime(boolean realTime) {
        isRealTime = realTime;
    }

    public int getDeadline() {
        return deadline;
    }

    public void setDeadline(int deadline) {
        this.deadline = deadline;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getBlock() {
        return block;
    }

    public void setBlock(int block) {
        this.block = block;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString()
    {
        String deadlineStr = isRealTime ? String.format("%4d", deadline) : "BRAK";
        return String.format("%s [Zgłoszenie: %3d | Blok: %3d | Deadline: %s]", id, arrivalTime, block, deadlineStr);
    }
}
