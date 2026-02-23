import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    String date = "2023-03-01T13:00:00Z";
        OffsetDateTime dateTime = OffsetDateTime.parse(date);
        String dateString = dateTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM));
        System.out.println(dateString);
        OffsetDateTime nuovaData = dateTime.plusYears(1).minusMonths(1).plusDays(7);
        String dataDef = nuovaData.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM));
        System.out.println(dataDef);



    }
}