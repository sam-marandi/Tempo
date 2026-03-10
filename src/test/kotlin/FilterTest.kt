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
        assertEquals("", filteredExpected.formatString(), filteredActual.formatString())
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