package org.example.Utils

interface Hierarchy {
    /** The number of nodes in the hierarchy. */
    val size: Int

    /**
     * Returns the unique ID of the node identified by the hierarchy index. The depth for this node will be `depth(index)`.
     * @param index must be non-negative and less than [size]
     * */
    fun nodeId(index: Int): Int

    /**
     * Returns the depth of the node identified by the hierarchy index. The unique ID for this node will be `nodeId(index)`.
     * @param index must be non-negative and less than [size]
     * */
    fun depth(index: Int): Int

    /**
     * Returns a string representation of the hierarchy for easy visualization and testing.
     *
     * @return A formatted string representing the nodes and their depths.
     */
    fun formatString(): String {
        return (0 until size).joinToString(
            separator = ", ",
            prefix = "[",
            postfix = "]"
        ) { i -> "${nodeId(i)}:${depth(i)}" }
    }

    /**
     * Filters the nodes of this [Hierarchy] using the provided predicate while
     * preserving the hierarchical structure.The relative ordering and depth of the remaining nodes are preserved.
     *
     * @param nodeIdPredicate a function that returns `true` for node IDs that
     * should be included in the resulting hierarchy.
     *
     * @return a new [Hierarchy] containing only nodes that satisfy the predicate
     * and whose ancestors are also included.
     */
    fun filter(nodeIdPredicate: (Int) -> Boolean): Hierarchy
}