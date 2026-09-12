import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Deque;
import java.util.LinkedList;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

    @Test
    /** In this test, we add three elements to verify that addFirst works correctly. */
    public void addFirstTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addFirst("back"); // after this call we expect: ["back"]
        lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
        lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]

        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    // Below, you'll write your own tests for LinkedListDeque61B.
    public void addFirstFromEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("a");
        assertThat(lld.toList()).containsExactly("a").inOrder();
    }

    @Test
    public void addLastFromEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        assertThat(lld.toList()).containsExactly("a").inOrder();
    }

    @Test
    public void addFirstNonemptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addFirst("b");
        assertThat(lld.toList()).containsExactly("b", "a").inOrder();
    }

    @Test
    public void addLastNonemptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("a");
        lld.addLast("b");
        assertThat(lld.toList()).containsExactly("a", "b").inOrder();
    }

    /* ---------------- toList Flags ---------------- */

    @Test
    public void toListEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.toList()).containsExactly();
    }

    @Test
    public void toListNonemptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        assertThat(lld.toList()).containsExactly("a", "b").inOrder();
    }

    /* ---------------- Add After Remove Flags ---------------- */

    @Test
    public void addFirstAfterRemoveToEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("a");
        lld.removeFirst();
        lld.addFirst("b");
        assertThat(lld.toList()).containsExactly("b").inOrder();
    }

    @Test
    public void addLastAfterRemoveToEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.removeLast();
        lld.addLast("b");
        assertThat(lld.toList()).containsExactly("b").inOrder();
    }

    /* ---------------- Remove Flags ---------------- */

    @Test
    public void removeFirstTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        assertThat(lld.removeFirst()).isEqualTo("a");
    }

    @Test
    public void removeLastTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        assertThat(lld.removeLast()).isEqualTo("c");
    }

    @Test
    public void removeFirstToEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        lld.removeLast();
        lld.removeLast();
        assertThat(lld.removeFirst()).isEqualTo("a");
    }

    @Test
    public void removeLastToEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        lld.removeFirst();
        lld.removeFirst();
        assertThat(lld.removeLast()).isEqualTo("c");
    }

    @Test
    public void removeFirstToOneTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        lld.removeLast();
        assertThat(lld.removeFirst()).isEqualTo("a");
    }

    @Test
    public void removeLastToOneTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        lld.removeFirst();
        assertThat(lld.removeLast()).isEqualTo("c");
    }

    /* ---------------- Get Flags ---------------- */

    @Test
    public void getFirstEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.getFirst()).isNull();
    }

    @Test
    public void getLastEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.getLast()).isNull();
    }

    @Test
    public void getFirstValidTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        assertThat(lld.getFirst()).isEqualTo("a");
    }

    @Test
    public void getLastValidTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        assertThat(lld.getLast()).isEqualTo("b");
    }

    @Test
    public void getValidTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        assertThat(lld.get(0)).isEqualTo("a");
        assertThat(lld.get(1)).isEqualTo("b");
        assertThat(lld.get(2)).isEqualTo("c");
    }

    @Test
    public void getOobLargeTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        assertThat(lld.get(10)).isNull();
    }

    @Test
    public void getOobNegTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        assertThat(lld.get(-1)).isNull();
    }

    @Test
    public void getRecursiveValidTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.addLast("b");
        lld.addLast("c");

        assertThat(lld.getRecursive(0)).isEqualTo("a");
        assertThat(lld.getRecursive(1)).isEqualTo("b");
        assertThat(lld.getRecursive(2)).isEqualTo("c");
    }

    @Test
    public void getRecursiveOobLargeTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        assertThat(lld.getRecursive(10)).isNull();
    }

    @Test
    public void getRecursiveOobNegTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        assertThat(lld.getRecursive(-1)).isNull();
    }

    /* ---------------- Size Flags ---------------- */

    @Test
    public void sizeTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.size()).isEqualTo(0);

        lld.addLast("a");
        assertThat(lld.size()).isEqualTo(1);
    }

    @Test
    public void sizeAfterRemoveToEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addLast("a");
        lld.removeFirst();
        assertThat(lld.size()).isEqualTo(0);
    }

    @Test
    public void sizeAfterRemoveFromEmptyTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.removeFirst();
        assertThat(lld.size()).isEqualTo(0);
    }

    /* ---------------- IsEmpty Flags ---------------- */

    @Test
    public void isEmptyTrueTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        assertThat(lld.isEmpty()).isTrue();
    }

    @Test
    public void isEmptyFalseTest() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst("a");
        assertThat(lld.isEmpty()).isFalse();
    }
}