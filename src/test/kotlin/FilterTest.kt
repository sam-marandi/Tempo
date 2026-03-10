import org.example.Utils.Hierarchy
import kotlin.test.DefaultAsserter.assertEquals
import kotlin.test.Test
import kotlin.test.assertFailsWith

class FilterTest {
    @Test
    fun testFilter() {
        val unfiltered: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11),
            intArrayOf(0, 1, 2, 3, 1, 0, 1, 0, 1, 1, 2)
        )
        val filteredActual: Hierarchy = unfiltered.filter { nodeId -> nodeId % 3 != 0 }
        val filteredExpected: Hierarchy = ArrayBasedHierarchy(
            intArrayOf(1, 2, 5, 8, 10, 11),
            intArrayOf(0, 1, 1, 0, 1, 2))
        assertEquals("Filtering should remove non valid nodes and their subtrees while preserving valid hierarchy structure.", filteredExpected.formatString(), filteredActual.formatString())
    }

    @Test
    fun testFilterEmptyHierarchy() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )

        val filtered = hierarchy.filter { it != 2 }

        val expected = ArrayBasedHierarchy(
            intArrayOf(),
            intArrayOf()
        )

        assertEquals("Filtering an empty hierarchy should return an empty hierarchy.", expected.formatString(), filtered.formatString())
    }

    @Test
    fun testNoFiltering() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3),
            intArrayOf(0,1,1)
        )

        val filtered = hierarchy.filter { true }

        assertEquals("When predicate always returns true, the hierarchy should remain unchanged.",hierarchy.formatString(), filtered.formatString())
    }

    @Test
    fun testFilterAllNodesRemoved() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3),
            intArrayOf(0,1,1)
        )
        val filtered = hierarchy.filter { false }
        val expected = ArrayBasedHierarchy(intArrayOf(), intArrayOf())
        assertEquals("When predicate always returns false, all nodes should be removed and the result should be an empty hierarchy.", expected.formatString(), filtered.formatString())
    }

    @Test
    fun testRemoveRootRemovesSubtree() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3),
            intArrayOf(0,1,2)
        )

        val filtered = hierarchy.filter { it != 1 }

        assertEquals("Removing the root node should remove the entire subtree beneath it.","[]", filtered.formatString())
    }

    @Test
    fun testKeepOnlyRoots() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3,4),
            intArrayOf(0,1,0,1)
        )

        val filtered = hierarchy.filter { it == 1 || it == 3 }

        val expected = ArrayBasedHierarchy(
            intArrayOf(1,3),
            intArrayOf(0,0)
        )

        assertEquals("Filtering should keep only root nodes that satisfy the predicate and remove their children.",expected.formatString(), filtered.formatString())
    }

    @Test
    fun testFilterMiddleNodeRemovesChildren() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3,4),
            intArrayOf(0,1,2,3)
        )

        val filtered = hierarchy.filter { it != 2 }

        val expected = ArrayBasedHierarchy(
            intArrayOf(1),
            intArrayOf(0)
        )

        assertEquals("Removing a middle node should also remove all of its descendant nodes.",expected.formatString(), filtered.formatString())
    }

    @Test
    fun testFilterWithDepthJump() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3,4),
            intArrayOf(0,1,3,4) // jumps in depth
        )
        val filtered = hierarchy.filter { it != 2 }
        val expected = ArrayBasedHierarchy(
            intArrayOf(1),
            intArrayOf(0)
        )
        assertEquals("Filtering should correctly handle hierarchies with depth jumps and remove descendants of filtered nodes.", expected.formatString(), filtered.formatString())
    }

    @Test
    fun testNodeIdNegativeIndex() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3),
            intArrayOf(0,1,1)
        )

        assertFailsWith<IllegalArgumentException> {
            hierarchy.nodeId(-1)
        }
    }

    @Test
    fun testDepthIndexOutOfBounds() {
        val hierarchy = ArrayBasedHierarchy(
            intArrayOf(1,2,3),
            intArrayOf(0,1,1)
        )

        assertFailsWith<IllegalArgumentException> {
            hierarchy.depth(3)
        }
    }
}