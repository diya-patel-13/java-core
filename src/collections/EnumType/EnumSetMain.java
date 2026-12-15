package collections.EnumType;

import java.util.EnumSet;

enum day{
    MON,
    TUE,
    WED,
    THU,
    FRI,
    SAT,
    SUN
}

public class EnumSetMain{
    public static void main(String[] args) {
        EnumSet<day> syncUpDays = EnumSet.of(day.MON,day.WED,day.FRI);
        System.out.println(syncUpDays);
    }
}