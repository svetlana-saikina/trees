package tree.node

class BinaryTreeNode<K: Comparable<K>, V>(
    key: K,
    value: V
) : SearchTreeNode<K, V, BinaryTreeNode<K, V>>(key, value)
//к параметрам необязательно сразу приписывать var/val,
// класс можно использовать сразу после объявления (даже до наследование его же от другого),
// при наследовании всегда необходимо вызывать конструктор класс