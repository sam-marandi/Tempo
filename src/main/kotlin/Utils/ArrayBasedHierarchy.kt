import org.example.Utils.Hierarchy

class ArrayBasedHierarchy(
    private val myNodeIds: IntArray,
    private val myDepths: IntArray,
) : Hierarchy {
    override val size: Int = myDepths.size

    override fun nodeId(index: Int): Int {
        checkIndex(index)
        return myNodeIds[index]
    }

    override fun depth(index: Int): Int {
        checkIndex(index)
        return myDepths[index]
    }

    override fun filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy {
        val resultIds = mutableListOf<Int>()
        val resultDepths = mutableListOf<Int>()

        // Stack of valid ancestors: Pair(depth, isValid) (max size could be the length of deepest tree)
        val ancestorQueue = ArrayDeque<Pair<Int, Boolean>>()

        for (i in 0 until size) {
            val id = nodeId(i)
            val depth = depth(i)

            // Remove ancestors deeper than or equal to current node's depth: reset to the current node's ancestor
            while (ancestorQueue.isNotEmpty() && ancestorQueue.last().first >= depth) {
                ancestorQueue.removeLast()
            }

            // Determine if parent is valid
            val parentValid = ancestorQueue.all { it.second }

            // Include current node only if all ancestors are valid and  predicate passes (skips predicate check if parent is not valid)
            val include = parentValid && nodeIdPredicate(id)

            // Push current node to stack
            ancestorQueue.addLast(depth to include)

            if (include) {
                resultIds.add(id)
                resultDepths.add(depth)
            }
        }

        return ArrayBasedHierarchy(
            resultIds.toIntArray(),
            resultDepths.toIntArray()
        )
    }

    /**
     * Checks whether the given [index] is within the valid range of this collection.
     * The valid range is `0` (inclusive) up to `size` (exclusive).
     *
     * @param index The index to validate.
     *
     * @throws IllegalArgumentException if [index] is negative or greater than or equal to [size].
     */
    private fun checkIndex(index: Int) {
        require(index in 0 until size) {
            "Index $index is out of bounds. Valid range is [0, ${size - 1}]"
        }
    }
}