


package kitaptekrar.java.bolum_9.test;



public class StopWatch {

    private long startTime;
    private long endTime;
    
    public StopWatch(){
        startTime= System.currentTimeMillis();
    }
    
    public String setTime(long startTime, long endTime){
        this.startTime=startTime;
        this.endTime=endTime;
        return String.format("Start: %s End: %s", startTime, endTime);
    }
    
    public long time(){
        startTime = System.currentTimeMillis();
    }
    
    public double getStartTime(){
        return startTime;
        
    }
    public double getEndTime(){
        return endTime;
        
    }
    
    
    
    
    
    
}
