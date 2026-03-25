import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class ReaderEx {
public static void main(String[] args) {
try {
StringBuilder sb = new StringBuilder();
try(BufferedReader br = new BufferedReader(new FileReader("D:\\EAD\\ReaderEx.java"))){
String str;
while ((str = br.readLine()) != null){
sb.append(str).append("\n");
}
}
System.out.printf(sb.toString());
} catch (IOException ex) {
ex.printStackTrace();
}
}
}