import java.util.Calendar;
import java.util.Date;

public class Five_OldDateTimeDemo {

    public static void main(String[] args) {

        // Creating a Date object representing "right now"
        Date now = new Date();
        System.out.println("Current date/time: " + now);

        // Creating a SPECIFIC date the confusing old way
        Calendar calendar = Calendar.getInstance();
        calendar.set(2026, Calendar.MAY, 29); // Month is 0-indexed! MAY = 4, not 5
        Date joiningDate = calendar.getTime();
        System.out.println("Joining date: " + joiningDate);

        // The mutability problem - this is the dangerous part
        Date originalDate = new Date();
        System.out.println("Before change: " + originalDate);

        changeDate(originalDate); // pass the SAME object into a method

        System.out.println("After change: " + originalDate);
        // Notice: originalDate got modified even though we didn't
        // reassign it ourselves! The method silently changed it.
    }

    static void changeDate(Date date) {
        date.setTime(0); // this mutates the SAME object, not a copy!
    }
}

/*

new Date() creates an object representing the current moment. So far, normal.

The Calendar part shows the classic gotcha: months are numbered starting from 0, so January is 0 and May is 4. People constantly got this wrong and accidentally created dates a month off — a very real, very common bug.

The scary part is the bottom section. originalDate is created in main, and a reference to it (an arrow pointing to it on the Heap) is passed into changeDate. Inside changeDate, calling date.setTime(0) doesn't create a new date — it reaches into the same Heap object and edits it directly. So when control returns to main, originalDate has silently changed, even though main never touched it again itself. This is what "mutable" means, and it's exactly the kind of bug that's brutal to track down in a big codebase, especially with multiple threads touching the same object at once — which is very relevant to server/SRE-style code.


*/