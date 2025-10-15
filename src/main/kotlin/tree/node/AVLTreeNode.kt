package tree.node

class AVLTreeNode<K: Comparable<K>, V>(
    key: K,
    value: V,
    var height: Int = 0
) : SearchTreeNode<K, V, AVLTreeNode<K, V>>(key, value)