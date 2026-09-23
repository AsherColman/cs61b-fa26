import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.google.common.truth.Truth.assertThat;

public class ArrayDeque61BTest {
    @Test
    @DisplayName("Add First Test")
    public void testAddFirstFromEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addFirst("a");
        assertThat(ad.toList()).containsExactly("a").inOrder();
    }

    @Test
    @DisplayName("addLast on empty deque")
    public void testAddLastFromEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        assertThat(ad.toList()).containsExactly("a").inOrder();
    }

    @Test
    @DisplayName("addFirst on non-empty deque")
    public void testAddFirstNonEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("b");
        ad.addFirst("a");
        assertThat(ad.toList()).containsExactly("a", "b").inOrder();
    }

    @Test
    @DisplayName("addLast on non-empty deque")
    public void testAddLastNonEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addFirst("a");
        ad.addLast("b");
        assertThat(ad.toList()).containsExactly("a", "b").inOrder();
    }

    @Test
    @DisplayName("addFirst triggers resize up")
    public void testAddFirstTriggerResize() {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        // Starting capacity is 8, so adding 12 items guarantees triggering a resize up
        for (int i = 0; i < 12; i++) {
            ad.addFirst(i);
        }
        assertThat(ad.size()).isEqualTo(12);
        assertThat(ad.get(0)).isEqualTo(11);
        assertThat(ad.get(11)).isEqualTo(0);
    }

    @Test
    @DisplayName("addLast triggers resize up")
    public void testAddLastTriggerResize() {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        for (int i = 0; i < 12; i++) {
            ad.addLast(i);
        }
        assertThat(ad.size()).isEqualTo(12);
        assertThat(ad.get(0)).isEqualTo(0);
        assertThat(ad.get(11)).isEqualTo(11);
    }

    // --- Flags: Add after remove tests ---

    @Test
    @DisplayName("addFirst after removing all items to empty")
    public void testAddFirstAfterRemoveToEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addFirst("a");
        ad.removeFirst();
        ad.addFirst("b");
        assertThat(ad.toList()).containsExactly("b").inOrder();
    }

    @Test
    @DisplayName("addLast after removing all items to empty")
    public void testAddLastAfterRemoveToEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.removeLast();
        ad.addLast("b");
        assertThat(ad.toList()).containsExactly("b").inOrder();
    }

    // --- Task 4, 5 & 11: Get Tests ---

    @Test
    @DisplayName("getFirst on empty deque returns null")
    public void testGetFirstEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        assertThat(ad.getFirst()).isNull();
    }

    @Test
    @DisplayName("getFirst on valid non-empty deque")
    public void testGetFirstValid() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("front");
        ad.addLast("back");
        assertThat(ad.getFirst()).isEqualTo("front");
    }

    @Test
    @DisplayName("getLast on empty deque returns null")
    public void testGetLastEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        assertThat(ad.getLast()).isNull();
    }

    @Test
    @DisplayName("getLast on valid non-empty deque")
    public void testGetLastValid() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("front");
        ad.addLast("back");
        assertThat(ad.getLast()).isEqualTo("back");
    }

    @Test
    @DisplayName("get with valid index")
    public void testGetValid() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.addLast("c");
        assertThat(ad.get(1)).isEqualTo("b");
    }

    @Test
    @DisplayName("get out of bounds large")
    public void testGetOobLarge() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        assertThat(ad.get(10)).isNull();
        assertThat(ad.get(1)).isNull();
    }

    @Test
    @DisplayName("get out of bounds negative")
    public void testGetOobNeg() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        assertThat(ad.get(-1)).isNull();
    }

    // --- Task 6 & 11: Size and isEmpty Tests ---

    @Test
    @DisplayName("isEmpty returns correct boolean")
    public void testIsEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        assertThat(ad.isEmpty()).isTrue();
        ad.addLast("a");
        assertThat(ad.isEmpty()).isFalse();
    }

    @Test
    @DisplayName("size tracks additions")
    public void testSize() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        assertThat(ad.size()).isEqualTo(0);
        ad.addLast("a");
        ad.addLast("b");
        assertThat(ad.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("size after remove to empty")
    public void testSizeAfterRemoveToEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.removeFirst();
        assertThat(ad.size()).isEqualTo(0);
    }

    @Test
    @DisplayName("size after remove from empty")
    public void testSizeAfterRemoveFromEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.removeFirst();
        ad.removeLast();
        assertThat(ad.size()).isEqualTo(0);
    }

    // --- Task 7 & 11: toList Tests ---

    @Test
    @DisplayName("toList on empty deque")
    public void testToListEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        assertThat(ad.toList()).isEmpty();
    }

    @Test
    @DisplayName("toList on non-empty deque")
    public void testToListNonEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        assertThat(ad.toList()).containsExactly("a", "b").inOrder();
    }

    // --- Task 8, 10 & 11: Remove and Resizing Down Tests ---

    @Test
    @DisplayName("removeFirst on deque with multiple elements")
    public void testRemoveFirst() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.addLast("c");
        assertThat(ad.removeFirst()).isEqualTo("a");
        assertThat(ad.toList()).containsExactly("b", "c").inOrder();
    }

    @Test
    @DisplayName("removeLast on deque with multiple elements")
    public void testRemoveLast() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.addLast("c");
        assertThat(ad.removeLast()).isEqualTo("c");
        assertThat(ad.toList()).containsExactly("a", "b").inOrder();
    }

    @Test
    @DisplayName("removeFirst down to empty")
    public void testRemoveFirstToEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.removeFirst();
        assertThat(ad.removeFirst()).isEqualTo("b");
        assertThat(ad.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("removeLast down to empty")
    public void testRemoveLastToEmpty() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.removeLast();
        assertThat(ad.removeLast()).isEqualTo("a");
        assertThat(ad.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("removeFirst down to one element")
    public void testRemoveFirstToOne() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.addLast("c");
        ad.removeFirst();
        assertThat(ad.size()).isEqualTo(2);
        assertThat(ad.removeFirst()).isEqualTo("b");
        assertThat(ad.size()).isEqualTo(1);
        assertThat(ad.getFirst()).isEqualTo("c");
    }

    @Test
    @DisplayName("removeLast down to one element")
    public void testRemoveLastToOne() {
        Deque61B<String> ad = new ArrayDeque61B<>();
        ad.addLast("a");
        ad.addLast("b");
        ad.addLast("c");
        ad.removeLast();
        assertThat(ad.size()).isEqualTo(2);
        assertThat(ad.removeLast()).isEqualTo("b");
        assertThat(ad.size()).isEqualTo(1);
        assertThat(ad.getLast()).isEqualTo("a");
    }

    @Test
    @DisplayName("removeFirst triggers resize down")
    public void testRemoveFirstTriggerResize() {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        // Add 32 items to resize capacity to 32
        for (int i = 0; i < 32; i++) {
            ad.addLast(i);
        }
        // Remove down to 7 items (which is < 25% of 32) to force resize down
        for (int i = 0; i < 25; i++) {
            ad.removeFirst();
        }
        assertThat(ad.size()).isEqualTo(7);
        assertThat(ad.getFirst()).isEqualTo(25);
    }

    @Test
    @DisplayName("removeLast triggers resize down")
    public void testRemoveLastTriggerResize() {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        for (int i = 0; i < 32; i++) {
            ad.addLast(i);
        }
        for (int i = 0; i < 25; i++) {
            ad.removeLast();
        }
        assertThat(ad.size()).isEqualTo(7);
        assertThat(ad.getLast()).isEqualTo(6);
    }

    @Test
    @DisplayName("Triggers both resize up and resize down in sequence")
    public void testResizeUpAndResizeDown() {
        Deque61B<Integer> ad = new ArrayDeque61B<>();
        for (int i = 0; i < 32; i++) {
            ad.addLast(i);
        }
        for (int i = 0; i < 28; i++) {
            ad.removeFirst();
        }
        assertThat(ad.size()).isEqualTo(4);
        assertThat(ad.toList()).containsExactly(28, 29, 30, 31).inOrder();
    }

}
