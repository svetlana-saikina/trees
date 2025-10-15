package tree

import tree.node.SearchTreeNode

abstract class AbstractSearchTree<K: Comparable<K>, V, Node: SearchTreeNode<K, V, Node>> {
    protected var root: Node? = null

    abstract fun insert(key: K, value: V)
    abstract fun delete(key: K): Boolean

    fun inOrderTraversal() {
        inOrderTraversalRecursive(root)
    }

    private fun inOrderTraversalRecursive(node: Node?) {
        if (node == null) return
        inOrderTraversalRecursive(node.left)
        println("${node.key}: ${node.value}")
        inOrderTraversalRecursive(node.right)
    }

    // Новый метод, возвращающий список
    fun inOrderList(): List<Pair<K, V>> {
        val result = mutableListOf<Pair<K, V>>()
        inOrderRecursive(root, result)
        return result
    }

    private fun inOrderRecursive(node: Node?, result: MutableList<Pair<K, V>>) {
        if (node == null) return
        inOrderRecursive(node.left, result)
        result.add(Pair(node.key, node.value))
        inOrderRecursive(node.right, result)
    }

    fun search(key: K): Pair<K, V>? {
        val result = searchRecursive(root, key)
        if (result == null) return null
        else return Pair(result.key, result.value)
    }

    private fun searchRecursive(node: Node?, key: K) : Node? {

        if (node == null) {
            return null
        }

        when {
            (key < node.key) -> return searchRecursive(node.left, key)
            (key > node.key) -> return searchRecursive(node.right, key)
        }

        return node
    }

    protected fun getMaxRecursive(node: Node?) : Node? {
        if (node == null) return null
        if (node.right != null) return getMaxRecursive(node.right)
        return node
    }

    // Проверка что дерево является валидным BST
    fun isValidBST(): Boolean {
        return isValidBSTRecursive(root, null, null)
    }

    private fun isValidBSTRecursive(node: Node?, min: K?, max: K?): Boolean {
        if (node == null) return true

        // Проверяем, что ключ находится в допустимом диапазоне
        if (min != null && node.key <= min) return false
        if (max != null && node.key >= max) return false

        // Рекурсивно проверяем левое и правое поддеревья
        return isValidBSTRecursive(node.left, min, node.key) &&
                isValidBSTRecursive(node.right, node.key, max)
    }

    // Проверка что in-order обход возвращает отсортированные ключи
    fun isInOrderSorted(): Boolean {
        val list = inOrderList()
        for (i in 1 until list.size) {
            if (list[i].first <= list[i - 1].first) {
                return false
            }
        }
        return true
    }
}