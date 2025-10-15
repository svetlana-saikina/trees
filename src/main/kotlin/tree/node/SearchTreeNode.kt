package tree.node

abstract class SearchTreeNode<K: Comparable<K>, V, Node> (
    var key: K,
    var value: V,
    var left: Node? = null,
    var right: Node? = null
)
//это синтаксический сахар!!! на самом деле происходит это:
//abstract class SearchTreeNode<K: Comparable<K>, V, Node> (
//    key: K,
//    value: V,
//    left: Node? = null,
//    right: Node? = null
//) {
//    var k = key
//    var v = value
//    var l = left
//    var r = right
// }