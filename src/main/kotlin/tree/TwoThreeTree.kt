package tree

class TwoThreeTree {
    private var root: Node? = null

    fun insert(key: Int) {
        root = insert(root, key)
    }

    fun search(key: Int): Boolean {
        return search(root, key) != null
    }

    fun remove(key: Int) {
        root = remove(root, key)
    }

    private class Node(var key1: Int) {
        var size: Int = 1
        var key2: Int = 0
        var key3: Int = 0

        var first: Node? = null
        var second: Node? = null
        var third: Node? = null
        var fourth: Node? = null
        var parent: Node? = null

        constructor(key: Int, first: Node?, second: Node?, third: Node?, fourth: Node?, parent: Node?) : this(key) {
            this.first = first
            this.second = second
            this.third = third
            this.fourth = fourth
            this.parent = parent
        }

        private fun find(key: Int): Boolean {
            for (i in 0 until size) {
                when (i) {
                    0 -> if (key1 == key) return true
                    1 -> if (key2 == key) return true
                    2 -> if (key3 == key) return true
                }
            }
            return false
        }

        private fun sort() {
            when (size) {
                2 -> if (key1 > key2) swap(::key1, ::key2)
                3 -> {
                    if (key1 > key2) swap(::key1, ::key2)
                    if (key1 > key3) swap(::key1, ::key3)
                    if (key2 > key3) swap(::key2, ::key3)
                }
            }
        }

        private fun swap(prop1: KMutableProperty<Int>, prop2: KMutableProperty<Int>) {
            val temp = prop1.getter.call(this)
            prop1.setter.call(this, prop2.getter.call(this))
            prop2.setter.call(this, temp)
        }

        fun insertToNode(key: Int) {
            when (size) {
                0 -> key1 = key
                1 -> key2 = key
                2 -> key3 = key
            }
            size++
            sort()
        }

        fun removeFromNode(key: Int) {
            when {
                size >= 1 && key1 == key -> {
                    key1 = key2
                    key2 = key3
                    size--
                }
                size == 2 && key2 == key -> {
                    key2 = key3
                    size--
                }
            }
        }

        fun becomeNode2(key: Int, first: Node?, second: Node?) {
            key1 = key
            key2 = 0
            key3 = 0
            this.first = first
            this.second = second
            this.third = null
            this.fourth = null
            this.parent = null
            size = 1
        }

        fun isLeaf(): Boolean = first == null && second == null && third == null

        fun getKey(index: Int): Int = when (index) {
            0 -> key1
            1 -> key2
            2 -> key3
            else -> throw IndexOutOfBoundsException("Invalid key index: $index")
        }

        fun getChild(index: Int): Node? = when (index) {
            0 -> first
            1 -> second
            2 -> third
            3 -> fourth
            else -> throw IndexOutOfBoundsException("Invalid child index: $index")
        }

        fun setChild(index: Int, node: Node?) {
            when (index) {
                0 -> first = node
                1 -> second = node
                2 -> third = node
                3 -> fourth = node
                else -> throw IndexOutOfBoundsException("Invalid child index: $index")
            }
            node?.parent = this
        }
    }

    private fun insert(node: Node?, key: Int): Node? {
        if (node == null) return Node(key)

        if (node.isLeaf()) {
            node.insertToNode(key)
        } else {
            when {
                key <= node.key1 -> insert(node.first, key)
                node.size == 1 || (node.size == 2 && key <= node.key2) -> insert(node.second, key)
                else -> insert(node.third, key)
            }
        }

        return split(node)
    }

    private fun split(node: Node): Node {
        if (node.size < 3) return node

        val x = Node(node.key1, node.first, node.second, null, null, node.parent)
        val y = Node(node.key3, node.third, node.fourth, null, null, node.parent)

        x.first?.parent = x
        x.second?.parent = x
        y.first?.parent = y
        y.second?.parent = y

        val parent = node.parent
        if (parent != null) {
            parent.insertToNode(node.key2)

            when {
                parent.first == node -> parent.first = null
                parent.second == node -> parent.second = null
                parent.third == node -> parent.third = null
            }

            // Сортировка детей при разделении
            when {
                parent.first == null -> {
                    parent.fourth = parent.third
                    parent.third = parent.second
                    parent.second = y
                    parent.first = x
                }
                parent.second == null -> {
                    parent.fourth = parent.third
                    parent.third = y
                    parent.second = x
                }
                else -> {
                    parent.fourth = y
                    parent.third = x
                }
            }

            return parent
        } else {
            x.parent = node
            y.parent = node
            node.becomeNode2(node.key2, x, y)
            return node
        }
    }

    private fun search(node: Node?, key: Int): Node? {
        if (node == null) return null

        if (node.find(key)) return node
        else if (key < node.key1) return search(node.first, key)
        else if ((node.size == 2 && key < node.key2) || node.size == 1) return search(node.second, key)
        else if (node.size == 2) return search(node.third, key)
        else return null
    }

    private fun searchMin(node: Node?): Node? {
        if (node == null) return null
        if (node.first == null) return node
        return searchMin(node.first)
    }

    private fun remove(node: Node?, key: Int): Node? {
        val item = search(node, key) ?: return node

        var targetNode = item
        val min = if (item.key1 == key) {
            searchMin(item.second)
        } else {
            searchMin(item.third)
        }

        if (min != null) {
            val keyToReplace = if (key == item.key1) item::key1 else item::key2
            val temp = keyToReplace.getter.call(item)
            keyToReplace.setter.call(item, min.key1)
            min.key1 = temp
            targetNode = min
        }

        targetNode.removeFromNode(key)
        return fix(targetNode)
    }

    private fun fix(leaf: Node): Node? {
        if (leaf.size == 0 && leaf.parent == null) {
            return null
        }
        if (leaf.size != 0) {
            return leaf.parent?.let { fix(it) } ?: leaf
        }

        val parent = leaf.parent ?: return leaf

        return when {
            parent.first?.size == 2 || parent.second?.size == 2 || parent.size == 2 ->
                redistribute(leaf)?.let { fix(it) } ?: leaf
            parent.size == 2 && parent.third?.size == 2 ->
                redistribute(leaf)?.let { fix(it) } ?: leaf
            else -> merge(leaf)?.let { fix(it) } ?: leaf
        }
    }

    private fun redistribute(leaf: Node): Node? {
        val parent = leaf.parent ?: return null
        val first = parent.first
        val second = parent.second
        val third = parent.third

        if (parent.size == 2 && first?.size ?: 0 < 2 && second?.size ?: 0 < 2 && third?.size ?: 0 < 2) {
            when (leaf) {
                first -> {
                    parent.first = parent.second
                    parent.second = parent.third
                    parent.third = null
                    parent.first?.insertToNode(parent.key1)

                    parent.first?.third = parent.first?.second
                    parent.first?.second = parent.first?.first

                    parent.first?.first = leaf.first ?: leaf.second
                    parent.first?.first?.parent = parent.first

                    parent.removeFromNode(parent.key1)
                    return parent
                }
                second -> {
                    first?.insertToNode(parent.key1)
                    parent.removeFromNode(parent.key1)

                    first?.third = leaf.first ?: leaf.second
                    first?.third?.parent = first

                    parent.second = parent.third
                    parent.third = null
                    return parent
                }
                third -> {
                    second?.insertToNode(parent.key2)
                    parent.third = null
                    parent.removeFromNode(parent.key2)

                    second?.third = leaf.first ?: leaf.second
                    second?.third?.parent = second
                    return parent
                }
            }
        } else if (parent.size == 2 && (first?.size == 2 || second?.size == 2 || third?.size == 2)) {
            // Реализация сложных случаев перераспределения
            // (сохранена логика оригинального кода)
            when (leaf) {
                third -> handleThirdLeafRedistribution(leaf, parent, second, first)
                second -> handleSecondLeafRedistribution(leaf, parent, first, third)
                first -> handleFirstLeafRedistribution(leaf, parent, second, third)
            }
        } else if (parent.size == 1) {
            leaf.insertToNode(parent.key1)

            when (leaf) {
                first -> handleFirstLeafSingleParent(leaf, parent, second)
                second -> handleSecondLeafSingleParent(leaf, parent, first)
            }
        }

        return parent
    }

    private fun handleThirdLeafRedistribution(leaf: Node, parent: Node, second: Node?, first: Node?) {
        if (leaf.first != null) {
            leaf.second = leaf.first
            leaf.first = null
        }

        leaf.insertToNode(parent.key2)

        when {
            second?.size == 2 -> {
                parent.key2 = second.key2
                second.removeFromNode(second.key2)
                leaf.first = second.third
                second.third = null
                leaf.first?.parent = leaf
            }
            first?.size == 2 -> {
                parent.key2 = second?.key1 ?: 0
                leaf.first = second?.second
                second?.second = second?.first

                leaf.first?.parent = leaf

                second?.key1 = parent.key1
                parent.key1 = first.key2
                first.removeFromNode(first.key2)

                second?.first = first.third
                second?.first?.parent = second
                first.third = null
            }
        }
    }

    private fun handleSecondLeafRedistribution(leaf: Node, parent: Node, first: Node?, third: Node?) {
        when {
            third?.size == 2 -> {
                if (leaf.first == null) {
                    leaf.first = leaf.second
                    leaf.second = null
                }
                leaf.insertToNode(parent.key2)
                parent.key2 = third.key1
                third.removeFromNode(third.key1)
                leaf.second = third.first
                leaf.second?.parent = leaf
                third.first = third.second
                third.second = third.third
                third.third = null
            }
            first?.size == 2 -> {
                if (leaf.second == null) {
                    leaf.second = leaf.first
                    leaf.first = null
                }
                leaf.insertToNode(parent.key1)
                parent.key1 = first.key2
                first.removeFromNode(first.key2)
                leaf.first = first.third
                leaf.first?.parent = leaf
                first.third = null
            }
        }
    }

    private fun handleFirstLeafRedistribution(leaf: Node, parent: Node, second: Node?, third: Node?) {
        if (leaf.first == null) {
            leaf.first = leaf.second
            leaf.second = null
        }

        leaf.insertToNode(parent.key1)

        when {
            second?.size == 2 -> {
                parent.key1 = second.key1
                second.removeFromNode(second.key1)
                leaf.second = second.first
                leaf.second?.parent = leaf
                second.first = second.second
                second.second = second.third
                second.third = null
            }
            third?.size == 2 -> {
                parent.key1 = second?.key1 ?: 0
                second?.key1 = parent.key2
                parent.key2 = third.key1
                third.removeFromNode(third.key1)
                leaf.second = second?.first
                leaf.second?.parent = leaf
                second?.first = second?.second
                second?.second = third.first
                second?.second?.parent = second
                third.first = third.second
                third.second = third.third
                third.third = null
            }
        }
    }

    private fun handleFirstLeafSingleParent(leaf: Node, parent: Node, second: Node?) {
        if (second?.size == 2) {
            parent.key1 = second.key1
            second.removeFromNode(second.key1)

            if (leaf.first == null) leaf.first = leaf.second

            leaf.second = second.first
            second.first = second.second
            second.second = second.third
            second.third = null
            leaf.second?.parent = leaf
        }
    }

    private fun handleSecondLeafSingleParent(leaf: Node, parent: Node, first: Node?) {
        if (first?.size == 2) {
            parent.key1 = first.key2
            first.removeFromNode(first.key2)

            if (leaf.second == null) leaf.second = leaf.first

            leaf.first = first.third
            first.third = null
            leaf.first?.parent = leaf
        }
    }

    private fun merge(leaf: Node): Node? {
        val parent = leaf.parent ?: return null

        return when (leaf) {
            parent.first -> mergeFirstChild(leaf, parent)
            parent.second -> mergeSecondChild(leaf, parent)
            else -> parent
        }
    }

    private fun mergeFirstChild(leaf: Node, parent: Node): Node? {
        parent.second?.insertToNode(parent.key1)
        parent.second?.third = parent.second?.second
        parent.second?.second = parent.second?.first

        parent.second?.first = leaf.first ?: leaf.second
        parent.second?.first?.parent = parent.second

        parent.removeFromNode(parent.key1)
        parent.first = null

        return if (parent.parent == null) {
            val newRoot = parent.second
            newRoot?.parent = null
            newRoot
        } else {
            parent
        }
    }

    private fun mergeSecondChild(leaf: Node, parent: Node): Node? {
        parent.first?.insertToNode(parent.key1)
        parent.first?.third = leaf.first ?: leaf.second
        parent.first?.third?.parent = parent.first

        parent.removeFromNode(parent.key1)
        parent.second = null

        return if (parent.parent == null) {
            val newRoot = parent.first
            newRoot?.parent = null
            newRoot
        } else {
            parent
        }
    }
}