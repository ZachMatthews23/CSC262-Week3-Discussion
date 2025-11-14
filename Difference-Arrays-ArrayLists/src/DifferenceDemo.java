import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates core differences between Java arrays and ArrayLists.
 * 
 * Key Differences Covered:
 * 1. Fixed size (arrays) vs. Dynamic size (ArrayLists)
 * 2. Primitive storage vs. Object wrapper storage
 * 3. Manual memory management vs. Automatic resizing
 * 4. Built-in methods and functionality
 */
public class DifferenceDemo {

    /**
     * Main method that runs demonstrations of both arrays and ArrayLists
     * to showcase their fundamental differences in Java programming.
     */
    public static void main(String[] args) {
        // Demonstrate array characteristics and limitations
        arrayExample();
        System.out.println("-----");
        // Demonstrate ArrayList advantages and object-oriented approach
        arrayListExample();
    }

    /**
     * Demonstrates the characteristics and limitations of Java arrays.
     * Shows fixed size, primitive storage, and manual memory management.
     */
    private static void arrayExample() {
        // Arrays have a fixed length determined at creation time and store primitives
        // directly.
        // This provides memory efficiency but lacks flexibility.
        int[] quizScores = { 88, 92, 79, 85 };
        System.out.println("Array scores: " + Arrays.toString(quizScores));
        System.out.println("Array length is fixed at creation: " + quizScores.length);

        // LIMITATION: Adding another value requires creating an entirely new array.
        // This is inefficient for frequent additions/removals and requires manual
        // management.
        quizScores = Arrays.copyOf(quizScores, quizScores.length + 1); // Create new array with +1 size
        quizScores[quizScores.length - 1] = 95; // Manually set the new element
        System.out.println("After manual resize: " + Arrays.toString(quizScores));

        // Note: The original array is now eligible for garbage collection
        // This process is memory-intensive and time-consuming for large datasets
    }

    /**
     * Demonstrates the advantages and object-oriented nature of ArrayLists.
     * Shows dynamic sizing, wrapper classes, and built-in methods.
     */
    private static void arrayListExample() {
        // ArrayList stores object references, so primitives use wrapper classes
        // (Integer).
        // This provides object-oriented benefits but uses more memory than primitive
        // arrays.
        List<Integer> quizScores = new ArrayList<>();

        // Adding elements one by one - ArrayList handles internal array management
        quizScores.add(88); // Autoboxing: int 88 becomes Integer object
        quizScores.add(92);
        quizScores.add(79);
        quizScores.add(85);
        System.out.println("ArrayList scores: " + quizScores);
        System.out.println("ArrayList size starts at: " + quizScores.size());

        // ADVANTAGE: ArrayList handles resizing internally—add/remove work without
        // manual copying.
        // The internal array automatically grows when capacity is exceeded (typically
        // doubles in size).
        quizScores.add(95);
        System.out.println("After add (automatic resize): " + quizScores);

        // ADVANTAGE: High-level operations such as remove are built-in, unlike raw
        // arrays.
        // Note: Using Integer.valueOf(79) to remove by value, not by index
        // This automatically handles element shifting and size adjustment
        quizScores.remove(Integer.valueOf(79));
        System.out.println("After remove (no manual shifting): " + quizScores);

        // Additional ArrayList benefits not shown here:
        // - Iterator support for enhanced for-loops and functional programming
        // - Built-in methods: contains(), indexOf(), clear(), etc.
        // - Type safety with generics (compile-time error prevention)
    }
}
