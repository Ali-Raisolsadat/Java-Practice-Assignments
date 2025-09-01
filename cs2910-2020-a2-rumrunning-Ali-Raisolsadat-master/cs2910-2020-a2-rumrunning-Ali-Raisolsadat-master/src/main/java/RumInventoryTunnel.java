import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 Add comments about this class here
 it is currently just stubs methods waiting to be completed
 */
public class RumInventoryTunnel implements Tunnel{
    private Node head;
    private Node tail;
    private Node middle;
    private int numOfBarrel;

    /**
     * Private Node class with next and previous pointers (since its a DLL)
     */
    private static class Node {
        public int data;
        public Node next;
        public Node previous;
    }

    /**
     * Constructor for The RumInventory class
     */
    public RumInventoryTunnel() {
        this.head = null;
        this.tail = null;
        this.middle = null;
        this.numOfBarrel = 0;
    }

    /**
     * Adds a barrel of rum to the front (side A) of the tunnel.
     * If the tunnel is empty, it initializes the head, tail, and middle to the new node.
     * Updates the head pointer and adjusts the middle pointer if needed.
     *
     * @param amtOfRum The amount of rum in the new barrel.
     */
    @Override
    public void addA(int amtOfRum) {
        ++numOfBarrel; // Increment the total number of barrels
        Node newNode = new Node(); // Create a new node to represent the new barrel
        newNode.data = amtOfRum;

        if (head == null) {
            // Tunnel is empty; initialize all pointers
            newNode.next = null;
            newNode.previous = null;
            head = newNode;
            tail = newNode;
            middle = newNode;
        } else {
            // Insert new node at the front (before the current head)
            newNode.next = head;
            newNode.previous = null;
            head.previous = newNode;
            head = newNode;

            // Adjust middle pointer if the number of barrels becomes odd
            if (numOfBarrel % 2 == 1) {
                middle = middle.previous;
            }
        }
    }

    /**
     * Removes and returns the barrel of rum at the front (side A) of the tunnel.
     * If the tunnel becomes empty after removal, all pointers are reset to null.
     * Updates the head pointer and adjusts the middle pointer if needed.
     *
     * @return The amount of rum in the removed barrel.
     * @throws NoSuchElementException if the tunnel is empty.
     */
    @Override
    public int removeA() {
        if (head == null) {
            throw new NoSuchElementException("There are no barrels in the tunnel!");
        } else {
            int amtOfRum = head.data; // Save the data to return
            --numOfBarrel; // Decrement the barrel count

            if (head == tail) {
                // Only one element was in the tunnel, now remove it
                head = tail = middle = null;
            } else {
                // Remove the head node and reassign the head
                head = head.next;
                head.previous = null;

                // Adjust middle pointer if the number of barrels becomes odd
                if (numOfBarrel % 2 == 1) {
                    middle = middle.next;
                }
            }

            return amtOfRum;
        }
    }

    /**
     * Adds a barrel of rum to the end (C-side) of the tunnel.
     * If the tunnel is empty, sets head, middle, and tail to the new node.
     * Otherwise, appends to the tail and updates the middle if the size becomes even.
     *
     * @param amtOfRum The amount of rum in the barrel to be added.
     */
    @Override
    public void addC(int amtOfRum) {
        Node newNode = new Node();
        newNode.data = amtOfRum;
        ++numOfBarrel;

        if (head == null) {
            // Tunnel is empty: initialize head, middle, and tail
            newNode.next = null;
            newNode.previous = null;
            head = middle = tail = newNode;
        } else {
            // Tunnel not empty: insert at the tail (end)
            newNode.next = null;
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;

            // If number of barrels becomes even, move middle forward
            if (numOfBarrel % 2 == 0) {
                middle = middle.next;
            }
        }
    }

    /**
     * Removes and returns a barrel of rum from the end (C-side) of the tunnel.
     * If the tunnel becomes empty after removal, all pointers are reset.
     * Adjusts the middle pointer appropriately if the size changes from even to odd.
     *
     * @return The amount of rum in the removed barrel.
     * @throws NoSuchElementException if the tunnel is empty.
     */
    @Override
    public int removeC() {
        if (tail == null) {
            throw new NoSuchElementException("There are no barrels in the tunnel!");
        } else {
            --numOfBarrel;
            int amtOfRum = tail.data;

            if (head.next == null) {
                // Only one node present; now tunnel becomes empty
                head = tail = middle = null;
            } else {
                // More than one node: remove from tail
                tail = tail.previous;
                tail.next = null;

                // If new size is even, move middle back
                if (numOfBarrel % 2 == 0) {
                    middle = middle.previous;
                }
            }

            return amtOfRum;
        }
    }

    /**
     * Adds a barrel of rum at the middle of the tunnel (B-side).
     * <p>
     * Insertion behavior depends on the number of barrels in the tunnel:
     * - If the tunnel is empty: initialize head, middle, and tail with the new node.
     * - If the number of barrels becomes odd after insertion: insert the new node **before** the middle.
     * - If the number of barrels becomes even after insertion: insert the new node **after** the middle.
     * </p>
     * The middle pointer is always updated to point to the newly inserted node.
     * Special handling ensures `tail` is correct when exactly 2 nodes exist after insertion.
     *
     * @param amtOfRum The amount of rum in the barrel to be added.
     */
    @Override
    public void addB(int amtOfRum) {
        Node newNode = new Node();
        newNode.data = amtOfRum;
        ++numOfBarrel;

        if (head == null) {
            // Case 1: First node in the list
            newNode.next = null;
            newNode.previous = null;
            head = middle = tail = newNode;
        } else {
            Node oldMiddle = middle;

            if (numOfBarrel % 2 == 1) {
                // Case 2: numOfBarrel is odd *after* the addition
                // Insert BEFORE the current middle
                newNode.next = oldMiddle;
                newNode.previous = oldMiddle.previous;

                oldMiddle.previous = newNode;

                if (newNode.previous != null) {
                    // Middle was not the head
                    newNode.previous.next = newNode;
                } else {
                    // Middle *was* the head
                    head = newNode;
                }
            } else {
                // Case 3: numOfBarrel is even *after* the addition
                // Insert AFTER the current middle
                newNode.previous = oldMiddle;
                newNode.next = oldMiddle.next;

                oldMiddle.next = newNode;

                if (newNode.next != null) {
                    // Middle was not the tail
                    newNode.next.previous = newNode;
                } else {
                    // Middle *was* the tail
                    tail = newNode;
                }
            }

            // Update the middle to the newly added node
            middle = newNode;
        }

        // Special handling when exactly 2 barrels exist
        if (numOfBarrel == 2) {
            // After adding the second node, list should look like: head <-> middle
            // Since we insert after head in this case, we need to update tail
            if (head.next != null) {
                tail = head.next;
            }
        }
    }

    /**
     * Removes and returns the amount of rum in the barrel located in the middle of the tunnel.
     * If there are only two barrels left, it removes the first barrel (head).
     * Updates the middle pointer appropriately based on the number of barrels after removal.
     * Throws NoSuchElementException if the tunnel is empty.
     *
     * @return the amount of rum in the removed middle barrel
     */
    @Override
    public int removeB() {
        // If the tunnel is empty, throw an exception
        if (middle == null) {
            throw new NoSuchElementException("There are no barrels in the tunnel!");
        }

        // Store the amount of rum in the middle barrel to return later
        final int amtOfRum = middle.data;
        final int currentSize = numOfBarrel;
        --numOfBarrel; // Decrease the barrel count

        // If there's only one barrel, reset all pointers
        if (head == tail && head == middle) {
            head = tail = middle = null;
        }
        // If only two barrels remain after removal, all pointers point to the same node
        else if (currentSize == 2) {
            tail = middle = head;
        }
        // Otherwise, remove the middle node and update the middle pointer
        else {
            Node tempNode;

            // If the new number of barrels is odd, shift middle to the previous node
            if (numOfBarrel % 2 == 1) {
                tempNode = middle.previous;

                // Remove middle from the list by updating pointers
                tempNode.next = middle.next;
                if (middle.next != null) {
                    middle.next.previous = tempNode;
                }
            }
            // If the new number of barrels is even, shift middle to the next node
            else {
                tempNode = middle.next;

                // Remove middle from the list by updating pointers
                tempNode.previous = middle.previous;
                if (middle.previous != null) {
                    middle.previous.next = tempNode;
                }
            }

            // Update middle to the new middle node
            middle = tempNode;
        }

        // Return the removed amount of rum
        return amtOfRum;
    }


    /**
     * Method to return the number of barrels in the tunnel
     * @return the number of barrels in the tunnel
     */
    @Override
    public int size() {
        return numOfBarrel; // Return the total number of barrels stored
    }

    /**
     * Method to return a barrel's amount of rum in a specified index (index for node in DLL)
     * @param index is the index value for the barrel
     * @return the amount of rum in the barrel
     */
    @Override
    public int get(int index) {
        // Throw exception if index is invalid
        if (index < 0 || index >= numOfBarrel) {
            throw new NoSuchElementException("Wrong index!");
        }

        Node current;
        int midIndex = numOfBarrel / 2;

        if (index == midIndex) {
            // If index is exactly the middle, return middle's data immediately (O(1))
            return middle.data;
        } else if (index < midIndex) {
            // If index is in the first half, start from head and traverse forward
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            // If index is in the second half, start from tail and traverse backward
            current = tail;
            for (int i = numOfBarrel - 1; i > index; i--) {
                current = current.previous;
            }
        }

        // Return the amount of rum in the barrel at the specified index
        return current.data;
    }

    /**
     * Method to create a new iterator for the tunnel (iterator for the DLL)
     * @return a new iterator
     */
    @Override
    public Iterator<Integer> iterator() {
        return new DLLIterator(); // Return a new instance of DLLIterator
    }

    /**
     * The DLL iterator class — implements bidirectional traversal over the doubly linked list
     */
    private class DLLIterator implements ListIterator<Integer> {
        private int index;                   // Current index in the traversal
        private final int numberOfNodes = size(); // Snapshot of the total node count at creation
        private Node current;               // Pointer to current node
        private Node lastAccessed;          // Last node returned (used in set/remove methods)

        /**
         * Iterator class constructor — initializes at head
         */
        public DLLIterator() {
            current = head;       // Start at the beginning
            lastAccessed = null;  // Nothing accessed yet
            index = 0;            // Start index at 0
        }

        /**
         * Checks if there is a next element in the list
         * @return true if next exists
         */
        @Override
        public boolean hasNext() {
            return index < numberOfNodes; // Only move forward if index < total nodes
        }

        /**
         * Returns the next element in the list
         * @return next element's value
         */
        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more barrels after this point!");
            }
            lastAccessed = current;         // Mark last node visited
            int amtOfRum = current.data;    // Extract data
            current = current.next;         // Move to next node
            index++;                        // Advance index
            return amtOfRum;                // Return rum amount
        }

        /**
         * Checks if there is a previous element in the list
         * @return true if previous exists
         */
        @Override
        public boolean hasPrevious() {
            return index > 0; // Can go backward if index > 0
        }

        /**
         * Returns the previous element in the list
         * @return previous element's value
         */
        @Override
        public Integer previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException("No more barrels before this point!");
            }
            current = current.previous;     // Move to previous node
            lastAccessed = current;         // Mark as last accessed
            index--;                        // Decrement index
            return current.data;            // Return rum amount
        }

        /**
         * Returns the index of the next element
         * @return next index
         */
        @Override
        public int nextIndex() {
            return index;
        }

        /**
         * Returns the index of the previous element
         * @return previous index
         */
        @Override
        public int previousIndex() {
            return index - 1;
        }

        /**
         * Optional remove method (not implemented)
         */
        @Override
        public void remove() {}

        /**
         * Optional set method (not implemented)
         */
        @Override
        public void set(Integer integer) {}

        /**
         * Optional add method (not implemented)
         */
        @Override
        public void add(Integer integer) {}

    }
}
