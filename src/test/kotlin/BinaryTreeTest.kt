package tree.tests

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import tree.BinaryTree

class BinaryTreeTest {
    private lateinit var tree: BinaryTree<Int, String>

    @BeforeEach
    fun setUp() {
        tree = BinaryTree()
    }

    // Тесты для пустого дерева
    @Test
    fun `search returns null for empty tree`() {
        assertNull(tree.search(10))
    }

    @Test
    fun `delete returns false for empty tree`() {
        assertFalse(tree.delete(10))
    }

    @Test
    fun `inOrderList returns empty list for empty tree`() {
        assertTrue(tree.inOrderList().isEmpty())
    }

    @Test
    fun `empty tree is valid BST`() {
        assertTrue(tree.isValidBST())
    }

    @Test
    fun `empty tree has sorted in-order traversal`() {
        assertTrue(tree.isInOrderSorted())
    }

    // Тесты для одного элемента
    @Test
    fun `insert and search single element`() {
        tree.insert(10, "Ten")
        assertEquals(Pair(10, "Ten"), tree.search(10))
    }

    @Test
    fun `single element tree is valid BST`() {
        tree.insert(10, "Ten")
        assertTrue(tree.isValidBST())
    }

    @Test
    fun `single element tree has sorted in-order traversal`() {
        tree.insert(10, "Ten")
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `inOrderList returns single element`() {
        tree.insert(10, "Ten")
        assertEquals(listOf(Pair(10, "Ten")), tree.inOrderList())
    }

    // Тесты для множественных элементов
    @Test
    fun `insert and search multiple elements`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")

        assertEquals(Pair(10, "Ten"), tree.search(10))
        assertEquals(Pair(5, "Five"), tree.search(5))
        assertEquals(Pair(15, "Fifteen"), tree.search(15))
        assertEquals(Pair(3, "Three"), tree.search(3))
        assertEquals(Pair(7, "Seven"), tree.search(7))
    }

    @Test
    fun `multiple elements form valid BST`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")

        assertTrue(tree.isValidBST())
    }

    @Test
    fun `inOrderList returns sorted elements for multiple elements`() {
        tree.insert(5, "Five")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")
        tree.insert(1, "One")
        tree.insert(9, "Nine")

        val expected = listOf(
            Pair(1, "One"),
            Pair(3, "Three"),
            Pair(5, "Five"),
            Pair(7, "Seven"),
            Pair(9, "Nine")
        )

        assertEquals(expected, tree.inOrderList())
        assertTrue(tree.isInOrderSorted())
    }

    // Тесты для обновления существующих ключей
    @Test
    fun `update existing key`() {
        tree.insert(10, "Ten")
        tree.insert(10, "Ten_Updated")

        assertEquals(Pair(10, "Ten_Updated"), tree.search(10))
    }

    @Test
    fun `update existing key maintains BST properties`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")

        tree.insert(10, "Ten_Updated")

        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())
    }

    // Тесты для удаления
    @Test
    fun `delete leaf node`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")

        assertTrue(tree.delete(5))
        assertNull(tree.search(5))
        assertEquals(Pair(10, "Ten"), tree.search(10))
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `delete node with one child`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(3, "Three")

        assertTrue(tree.delete(5))
        assertNull(tree.search(5))
        assertEquals(Pair(3, "Three"), tree.search(3))
        assertEquals(Pair(10, "Ten"), tree.search(10))
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `delete node with two children`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")

        assertTrue(tree.delete(5))
        assertNull(tree.search(5))
        assertEquals(Pair(3, "Three"), tree.search(3))
        assertEquals(Pair(7, "Seven"), tree.search(7))
        assertEquals(Pair(10, "Ten"), tree.search(10))
        assertEquals(Pair(15, "Fifteen"), tree.search(15))
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `delete root node`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")

        assertTrue(tree.delete(10))
        assertNull(tree.search(10))
        assertEquals(Pair(5, "Five"), tree.search(5))
        assertEquals(Pair(15, "Fifteen"), tree.search(15))
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `delete non-existent key`() {
        tree.insert(10, "Ten")

        assertFalse(tree.delete(20))
        assertEquals(Pair(10, "Ten"), tree.search(10))
        assertTrue(tree.isValidBST())
    }

    @Test
    fun `tree remains valid BST after multiple deletions`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")
        tree.insert(12, "Twelve")
        tree.insert(17, "Seventeen")

        tree.delete(5)
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        tree.delete(15)
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        tree.delete(10)
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        // Проверяем оставшиеся элементы
        val remaining = listOf(3, 7, 12, 17)
        val result = tree.inOrderList().map { it.first }
        assertEquals(remaining, result)
    }

    // Комплексные тесты
    @Test
    fun `complex operations maintain BST properties`() {
        // Вставляем элементы в разном порядке
        tree.insert(50, "A")
        tree.insert(25, "B")
        tree.insert(75, "C")
        tree.insert(10, "D")
        tree.insert(30, "E")
        tree.insert(60, "F")
        tree.insert(80, "G")
        tree.insert(5, "H")
        tree.insert(15, "I")

        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        // Удаляем несколько элементов
        tree.delete(25)
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        tree.delete(75)
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        tree.delete(50)
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        // Добавляем новые элементы
        tree.insert(35, "J")
        tree.insert(65, "K")
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        // Проверяем конечное состояние
        val expectedKeys = listOf(5, 10, 15, 30, 35, 60, 65, 80)
        val actualKeys = tree.inOrderList().map { it.first }
        assertEquals(expectedKeys, actualKeys)
    }

    @Test
    fun `in-order traversal after mixed operations`() {
        tree.insert(5, "Five")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")
        tree.insert(1, "One")
        tree.insert(9, "Nine")

        // Проверяем начальное состояние
        var expected = listOf(
            Pair(1, "One"),
            Pair(3, "Three"),
            Pair(5, "Five"),
            Pair(7, "Seven"),
            Pair(9, "Nine")
        )
        assertEquals(expected, tree.inOrderList())

        // Удаляем элемент и проверяем
        tree.delete(3)
        expected = listOf(
            Pair(1, "One"),
            Pair(5, "Five"),
            Pair(7, "Seven"),
            Pair(9, "Nine")
        )
        assertEquals(expected, tree.inOrderList())

        // Добавляем новый элемент и проверяем
        tree.insert(4, "Four")
        expected = listOf(
            Pair(1, "One"),
            Pair(4, "Four"),
            Pair(5, "Five"),
            Pair(7, "Seven"),
            Pair(9, "Nine")
        )
        assertEquals(expected, tree.inOrderList())
    }
}