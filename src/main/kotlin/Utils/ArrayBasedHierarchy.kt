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
        TODO("Not yet implemented")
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