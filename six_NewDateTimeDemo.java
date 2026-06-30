import java.time.*;
import java.time.format.DateTimeFormatter;

public class six_NewDateTimeDemo {

    public static void main(String[] args) {

        // 1. LocalDate - just a date, no time, no timezone
        LocalDate today = LocalDate.now();
        LocalDate joiningDate = LocalDate.of(2026, Month.MAY, 29); // MAY, not 4! Much clearer
        System.out.println("Today: " + today);
        System.out.println("Joining date: " + joiningDate);

        // 2. LocalTime - just a time, no date
        LocalTime now = LocalTime.now();
        LocalTime meetingTime = LocalTime.of(14, 30); // 2:30 PM
        System.out.println("Current time: " + now);
        System.out.println("Meeting time: " + meetingTime);

        // 3. LocalDateTime - date + time together, no timezone
        LocalDateTime joiningDateTime = LocalDateTime.of(joiningDate, meetingTime);
        System.out.println("Joining date+time: " + joiningDateTime);

        // 4. Immutability demo - the BIG difference from old Date
        LocalDate originalDate = LocalDate.of(2026, 6, 30);
        LocalDate changedDate = tryToChangeDate(originalDate);
        System.out.println("Original date (unchanged): " + originalDate);
        System.out.println("Changed date (new object): " + changedDate);

        // 5. ZonedDateTime - date + time + timezone
        ZonedDateTime hyderabadTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime newYorkTime = hyderabadTime.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("Hyderabad time: " + hyderabadTime);
        System.out.println("New York time: " + newYorkTime);

        // 6. Instant - exact point in universal time (great for logging/timestamps)
        Instant eventTimestamp = Instant.now();
        System.out.println("Event timestamp: " + eventTimestamp);

        // 7. Duration - time difference in hours/minutes/seconds
        Instant start = Instant.now();
        // pretend some work happens here...
        Instant end = start.plusSeconds(5);
        Duration timeTaken = Duration.between(start, end);
        System.out.println("Time taken: " + timeTaken.getSeconds() + " seconds");

        // 8. Period - time difference in years/months/days
        LocalDate startDate = LocalDate.of(2024, 1, 1);
        LocalDate endDate = LocalDate.of(2026, 5, 29);
        Period gap = Period.between(startDate, endDate);
        System.out.println("Gap: " + gap.getYears() + " years, "
                + gap.getMonths() + " months, " + gap.getDays() + " days");

        // 9. Formatting dates nicely
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        String formatted = joiningDate.format(formatter);
        System.out.println("Formatted joining date: " + formatted);
    }

    static LocalDate tryToChangeDate(LocalDate date) {
        // plusDays() does NOT modify 'date' - it returns a brand new LocalDate
        return date.plusDays(10);
    }
}

/*

LocalDate/LocalTime/LocalDateTime — these are just clean, readable containers for date and/or time info. Notice Month.MAY instead of a confusing number — much harder to get wrong than old Calendar.MAY (which was secretly 4).

The immutability demo is the most important part to understand. tryToChangeDate calls date.plusDays(10) — but this does not touch the original object at all. Instead, it builds a brand new LocalDate object on the Heap, with the new value, and returns it. The originalDate variable in main still points to its original, untouched Heap object. 
That's why printing originalDate afterward shows it completely unchanged — totally different behavior from the old Date.setTime() example above, where the original silently got corrupted.

ZonedDateTime — this is for when timezone genuinely matters, like coordinating a meeting between Hyderabad and New York. withZoneSameInstant takes the exact same real-world moment and just displays it according to a different timezone's clock — like two people looking at the same star through two different windows.

Instant — this represents a single absolute point in time, independent of any timezone or calendar — basically a very precise timestamp (used a lot in logging, metrics, and distributed systems, which lines up with SRE/monitoring work you've been doing with Prometheus etc).

Duration — measures gaps in small units (seconds, minutes, hours) — perfect for things like "how long did this script take to run."
Period — measures gaps in big calendar units (years, months, days) — perfect for things like "how much longer until I complete 1 year at this job."
DateTimeFormatter — converts a date object into a nicely formatted String for display, instead of the awkward default printout.
Stack and Heap, simply: every variable here (today, joiningDate, start, end, etc.) is just a Stack reference pointing to a small, immutable object sitting in the Heap. Whenever you call a method like plusDays(), plusSeconds(), or withZoneSameInstant(), a brand new Heap object gets created and a new Stack reference points to it — the old object is left completely alone, just sitting in the Heap until the Garbage Collector eventually clears it away since nothing points to it anymore (if nothing else is using it). This "always make something new instead of editing the old thing" behavior is exactly what makes java.time safe to share across multiple threads without locks, unlike old mutable Date.

*/