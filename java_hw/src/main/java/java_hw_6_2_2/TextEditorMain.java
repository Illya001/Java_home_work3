package java_hw_6_2_2;

public class TextEditorMain {
    public static void main(String[] args) {
        String sample = "  Hello. This is a sample text.  ";

        TextProcessor upper = new UpperCaseProcessor();
        TextProcessor reverse = new ReverseProcessor();
        TextProcessor trim = new TrimProcessor();

        System.out.println("Original: '" + sample + "'");

        System.out.println("\n=== UpperCaseProcessor ===");
        System.out.println("Processed: '" + upper.process(sample) + "'");
        System.out.println("removeDigits applied: '" + upper.removeDigits(sample) + "'");

        System.out.println("\n=== ReverseProcessor ===");
        System.out.println("Processed: '" + reverse.process(sample) + "'");
        System.out.println("removeDigits applied: '" + reverse.removeDigits(sample) + "'");

        System.out.println("\n=== TrimProcessor ===");
        System.out.println("Processed: '" + trim.process(sample) + "'");
        System.out.println("removeDigits applied: '" + trim.removeDigits(sample) + "'");
    }
}