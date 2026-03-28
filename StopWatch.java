public class StopWatch {
  private long startTime;
  private long endTime;

  public StopWatch(){
    startTime = System.currentTimeMillis();
  }

  //Getter nya
  public long getStartTime(){
    return startTime;
  }

  public long getEndTime(){
    return endTime;
  }

  //Method start
  public void start(){
    startTime = System.currentTimeMillis();
  }

  //Method stop
  public void stop(){
    endTime = System.currentTimeMillis();
  }

  //method untuk menghitung waktu yang dibutuhkan
  public long getEllapsedTime(){
    return endTime - startTime;
  }
}
