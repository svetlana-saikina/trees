package tree

import tree.node.BinaryTreeNode

class BinaryTree<K: Comparable<K>, V> : AbstractSearchTree<K, V, BinaryTreeNode<K, V>>() {

    override fun insert(key: K, value: V) {
        root = insertRecursive(root, key, value)
    }

    private fun insertRecursive(node: BinaryTreeNode<K, V>?, key: K, value: V): BinaryTreeNode<K, V> {
        if (node == null) {
            return BinaryTreeNode(key, value)
        }

        when {
            (key < node.key) -> node.left = insertRecursive(node.left, key, value)
            (key > node.key) -> node.right = insertRecursive(node.right, key, value)
            else -> node.value = value
        }

        return node
    }

    override fun delete(key: K): Boolean {
        val result = deleteRecursive(root, key)
        root = result
        if (result == null) return false
        else return true
    }

    private fun deleteRecursive(nodeFrom: BinaryTreeNode<K, V>?, key: K): BinaryTreeNode<K, V>? {
        var node: BinaryTreeNode<K, V>? = nodeFrom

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
        return node
    }
}

//    override fun delete(key: K): Pair<K, V>? {
//        val result = deleteRecursive(root, key)
//        root = result
//        if (result == null) return null
//        else return Pair(result.key, result.value)
//    }

//    fun deleteRecursive(node: BinaryTreeNode<K, V>?, key: K): BinaryTreeNode<K, V>? {
//        if (node == null) {
//            return null
//        }
//
//        when {
//            (key < node.key) -> {node.left = deleteRecursive(node.left, key)
//                return node}
//
//            (key > node.key) -> {node.right = deleteRecursive(node.right, key)
//                return node}
//
//            //старое: (node.left == null || node.right == null) -> node = if (node.left == null) node.right else node.left
//
//            else -> {
//                if (node.left == null) return node.right // Только правый ребенок или лист
//                if (node.right == null) return node.left // Только левый ребенок
//
//                val MaxInLeft = getMaxRecursive(node.left)
//                if (MaxInLeft != null) {
//                    node.key = MaxInLeft.key
//                    node.value = MaxInLeft.value
//                    node.left = deleteRecursive(node.left, MaxInLeft.key)
//                }
//            }
//        }
//        return node
//    }

//    override fun search(key: K): Pair<K, V>? {
//        val result = searchRecursive(root, key)
//        if (result == null) return null
//        else return Pair(result.key, result.value)
//    }
//
//    fun searchRecursive(node: BinaryTreeNode<K, V>?, key: K) : BinaryTreeNode<K, V>? {
//
//        if (node == null) {
//            return null
//        }
//
//        when {
//            (key < node.key) -> return searchRecursive(node.left, key)
//            (key > node.key) -> return searchRecursive(node.right, key)
//        }
//
//        return node
//    }