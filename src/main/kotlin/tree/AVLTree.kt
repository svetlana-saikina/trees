package tree

import tree.node.AVLTreeNode

class AVLTree<K: Comparable<K>, V> : AbstractSearchTree<K, V, AVLTreeNode<K, V>>() {

    private fun getHeight(node: AVLTreeNode<K, V>?) : Int {
        return node?.height ?: -1
    }

    private fun updateHeight(node: AVLTreeNode<K, V>?) {
        if (node == null) return
        node.height = Math.max(getHeight(node.left), getHeight(node.right)) + 1
    }

    private fun getBalance(node: AVLTreeNode<K, V>?) : Int {
        return if (node == null) 0 else getHeight(node.right) - getHeight(node.left)
    }

    private fun swap(nodeA: AVLTreeNode<K, V>?, nodeB: AVLTreeNode<K, V>?) {
        if (nodeA != null && nodeB != null) {
            val aKey = nodeA.key
            nodeA.key = nodeB.key
            nodeB.key = aKey
            val aValue = nodeA.value
            nodeA.value = nodeB.value
            nodeB.value = aValue
        }
    }

    private fun rightRotate(node: AVLTreeNode<K, V>) {
        swap(node, node.left)
        val buffer = node.right
        node.right = node.left
        node.left = node.right?.left
        node.right?.left = node.right?.right
        node.right?.right = buffer
        updateHeight(node.right)
        updateHeight(node)
    }

    private fun leftRotate(node: AVLTreeNode<K, V>) {
        swap(node, node.right)
        val buffer = node.left
        node.left = node.right
        node.right = node.left?.right
        node.left?.right = node.left?.left
        node.left?.left = buffer
        updateHeight(node.left)
        updateHeight(node)
    }

    private fun balance(node: AVLTreeNode<K, V>) {
        val Balance = getBalance(node)
        if (Balance == -2) {
            val left = node.left
            if (left != null)
            if (getBalance(left) == 1) leftRotate(left)
            rightRotate(node)
        }
        else if (Balance == 2) {
            val right = node.right
            if (right != null)
            if (getBalance(right) == 1) rightRotate(right)
            leftRotate(node)
        }
    }

    override fun insert(key: K, value: V) {
        root = insertRecursive(root, key, value)
    }

    private fun insertRecursive(node: AVLTreeNode<K, V>?, key: K, value: V) : AVLTreeNode<K, V> {
        if (node == null) {
            return AVLTreeNode(key, value)
        }

        when {
            (key < node.key) -> node.left = insertRecursive(node.left, key, value)
            (key > node.key) -> node.right = insertRecursive(node.right, key, value)
            else -> node.value = value
        }

        updateHeight(node)
        balance(node)

        return node
    }

    override fun delete(key: K): Boolean {
        val result = deleteRecursive(root, key)
        root = result
        if (result == null) return false
        else return true
    }

    private fun deleteRecursive(nodeFrom: AVLTreeNode<K, V>?, key: K): AVLTreeNode<K, V>? {
        var node: AVLTreeNode<K, V>? = nodeFrom

        if (node == null) return null
        else if (key < node.key) node.left = deleteRecursive(node.left, key)
        else if (key > node.key) node.right = deleteRecursive(node.right, key)
        else {
            if (node.left == null || node.right == null) {
                node = if (node.left == null) node.right else node.left
            } else {
                val maxInLeft = getMaxRecursive(node.left)
                if (maxInLeft != null) {
                    node.key = maxInLeft.key
                    node.value = maxInLeft.value
                    node.left = deleteRecursive(node.left, maxInLeft.key)
                }
            }
        }

        if (node != null) {
            updateHeight(node)
            balance(node)
        }

        return node
    }

    // Проверка балансировки AVL дерева
    fun isBalanced(): Boolean {
        return isBalancedRecursive(root)
    }

    private fun isBalancedRecursive(node: AVLTreeNode<K, V>?): Boolean {
        if (node == null) return true

        val balance = getBalance(node)
        val isCurrentNodeBalanced = balance in -1..1

        return isCurrentNodeBalanced &&
                isBalancedRecursive(node.left) &&
                isBalancedRecursive(node.right)
    }

    // Проверка корректности высот
    fun areHeightsCorrect(): Boolean {
        return areHeightsCorrectRecursive(root)
    }

    private fun areHeightsCorrectRecursive(node: AVLTreeNode<K, V>?): Boolean {
        if (node == null) return true

        val expectedHeight = maxOf(getHeight(node.left), getHeight(node.right)) + 1
        val isHeightCorrect = node.height == expectedHeight

        return isHeightCorrect &&
                areHeightsCorrectRecursive(node.left) &&
                areHeightsCorrectRecursive(node.right)
    }
}