package execute.Main.java;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sushi {
    private String location;
    private String comment;
    private String description;
    private String currentDateTime;

    public Sushi() {
        this.location = "こんにちは！ここは日本です！";
        this.comment = "この寿司はうまい";
        this.description = "寿司は和食です";
        
       
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        this.currentDateTime = "今の現在日時は" + now.format(formatter) + "です";
    }

    public void printInfo() {
        System.out.println(this.location);
        System.out.println(this.comment);
        System.out.println(this.description);
        System.out.println();
        System.out.println(this.currentDateTime);
    }
}
