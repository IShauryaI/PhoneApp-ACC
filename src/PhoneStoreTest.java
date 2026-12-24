import java.util.ArrayList;
import java.util.List;

/** Run with: java -ea -cp out PhoneStoreTest */
public class PhoneStoreTest {
    public static void main(String[] args) {
        PhoneStore.initPhones();
        PhoneStore.initDictionary();

        check(PhoneStore.parseFeatureValue("512 MB"), 0.5);
        check(PhoneStore.parseFeatureValue("12 GB"), 12.0);
        check(PhoneStore.parseFeatureValue("1400 mAh"), 1400.0);
        check(PhoneStore.parseFeatureValue("N/A"), 0.0);

        check(PhoneStore.findPhones("galaxy s2").size(), 4);
        check(PhoneStore.findPhones("IPHONE 13").get(0).model, "iPhone 13");
        check(PhoneStore.findPhones("nokia").size(), 0);

        check(PhoneStore.correct("samsang galxy"), "Samsung Galaxy");
        check(PhoneStore.correct("iphnoe 13"), "iPhone 13");
        check(PhoneStore.correct("nokia"), "nokia");
        check(PhoneStore.SpellChecker.levenshteinDistance("kitten", "sitting"), 3);
        check(PhoneStore.WordCompletion.getCompletions("ga", new ArrayList<>(PhoneStore.dictionary)), List.of("Galaxy"));

        String page = "Mail a.b@x.co, call +1 555-010-0199 or 555 010 0199. See https://x.co/help.";
        check(PhoneStore.TextAnalyser.getEmails(page), List.of("a.b@x.co"));
        check(PhoneStore.TextAnalyser.getPhoneNumbers(page), List.of("+1 555-010-0199", "555 010 0199"));
        check(PhoneStore.TextAnalyser.getURLs(page), List.of("https://x.co/help"));
        System.out.println("All checks passed");
    }

    private static void check(Object actual, Object expected) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
