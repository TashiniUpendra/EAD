import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
public class WriterEx {
public static void main(String[] args) {
try {
  try (BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\EAD\\Writeread.txt"))) {
  bw.write("This is Buffered Writer of Java IO. A very efficient way to write your text in to a file");
  //bw.flush();
}
  System.out.println("Success");
} 
catch (IOException ex)
 {
ex.printStackTrace();
}
}
}