import java.util.Random;

public class Main {
  public static void main(String[] args){
    int[]data = new int[100000];
    Random rand = new Random();

    for(int i=0;i<data.length;i++){
      data[i] = rand.nextInt(100000);
    }
    StopWatch sw = new StopWatch();
    sw.start();

    for(int i=0;i<data.length-1;i++){
      int minIndex = i;
      for(int j=i+1;j<data.length;j++){
        if(data[j] < data[minIndex]){
          minIndex = j;
        }
      }
      //tuker
      int temp = data[i];
      data[i] = data[minIndex];
      data[minIndex] = temp;
    }
    sw.stop(); // untuk menyetop waktu setelah proses selesai
    System.out.println("Waktu eksekusi yang dibutuhkan untuk mengurutkan 100 ribu angka: " + sw.getEllapsedTime() + " milidetik");
  }
}
