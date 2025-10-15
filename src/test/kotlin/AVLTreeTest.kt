package tree.tests

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import tree.AVLTree

class AVLTreeTest {
    private lateinit var tree: AVLTree<Int, String>

    @BeforeEach
    fun setUp() {
        tree = AVLTree()
    }

    // Базовые тесты (аналогичные BinaryTree)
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

    @Test
    fun `empty tree is balanced`() {
        assertTrue(tree.isBalanced())
    }

    @Test
    fun `empty tree has correct heights`() {
        assertTrue(tree.areHeightsCorrect())
    }

    // Тесты для одного элемента
    @Test
    fun `single element tree is balanced and valid`() {
        tree.insert(10, "Ten")

        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())
        assertEquals(Pair(10, "Ten"), tree.search(10))
    }

    // Тесты балансировки при последовательных вставках
    @Test
    fun `tree remains balanced after sequential insertions`() {
        tree.insert(1, "One")
        assertTrue(tree.isBalanced(), "Tree should remain balanced after inserting 1")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after inserting 1")
        assertTrue(tree.isValidBST(), "Tree should be valid BST after inserting 1")

        tree.insert(2, "Two")
        assertTrue(tree.isBalanced(), "Tree should remain balanced after inserting 2")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after inserting 2")
        assertTrue(tree.isValidBST(), "Tree should be valid BST after inserting 2")

        tree.insert(3, "Three")
        assertTrue(tree.isBalanced(), "Tree should remain balanced after inserting 3")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after inserting 3")
        assertTrue(tree.isValidBST(), "Tree should be valid BST after inserting 3")

        tree.insert(4, "Four")
        assertTrue(tree.isBalanced(), "Tree should remain balanced after inserting 4")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after inserting 4")
        assertTrue(tree.isValidBST(), "Tree should be valid BST after inserting 4")

        tree.insert(5, "Five")
        assertTrue(tree.isBalanced(), "Tree should remain balanced after inserting 5")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after inserting 5")
        assertTrue(tree.isValidBST(), "Tree should be valid BST after inserting 5")

        // Проверяем, что все элементы доступны
        for (i in 1..5) {
            assertEquals(Pair(i, when(i) {
                1 -> "One"
                2 -> "Two"
                3 -> "Three"
                4 -> "Four"
                5 -> "Five"
                else -> ""
            }), tree.search(i))
        }

        // Проверяем in-order обход
        val expected = (1..5).map { Pair(it, when(it) {
            1 -> "One"
            2 -> "Two"
            3 -> "Three"
            4 -> "Four"
            5 -> "Five"
            else -> ""
        }) }
        assertEquals(expected, tree.inOrderList())
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `tree remains balanced after reverse sequential insertions`() {
        tree.insert(5, "Five")
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())

        tree.insert(4, "Four")
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())

        tree.insert(3, "Three")
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())

        tree.insert(2, "Two")
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())

        tree.insert(1, "One")
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())
        assertTrue(tree.isValidBST())
        assertTrue(tree.isInOrderSorted())

        // Проверяем элементы
        for (i in 1..5) {
            assertNotNull(tree.search(i))
        }

        val expectedKeys = listOf(1, 2, 3, 4, 5)
        val actualKeys = tree.inOrderList().map { it.first }
        assertEquals(expectedKeys, actualKeys)
    }

    @Test
    fun `tree remains balanced after random insertions`() {
        val values = listOf(50, 25, 75, 10, 30, 60, 80, 5, 15, 27, 55, 65)

        for (value in values) {
            tree.insert(value, "Value$value")
            assertTrue(tree.isBalanced(),
                "Tree should remain balanced after inserting $value")
            assertTrue(tree.areHeightsCorrect(),
                "Heights should be correct after inserting $value")
            assertTrue(tree.isValidBST(),
                "Tree should remain valid BST after inserting $value")
            assertTrue(tree.isInOrderSorted(),
                "In-order traversal should remain sorted after inserting $value")
        }

        // Проверяем все элементы
        for (value in values) {
            assertEquals(Pair(value, "Value$value"), tree.search(value))
        }

        // Проверяем что in-order обход отсортирован
        val inOrderKeys = tree.inOrderList().map { it.first }
        assertEquals(inOrderKeys.sorted(), inOrderKeys)
    }

    // Тесты для обновления существующих ключей
    @Test
    fun `update existing key maintains balance`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")

        tree.insert(10, "Ten_Updated")

        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())
        assertTrue(tree.isValidBST())
        assertEquals(Pair(10, "Ten_Updated"), tree.search(10))
    }

    // Тесты для удаления с проверкой балансировки
    @Test
    fun `tree remains balanced after deletions`() {
        // Создаем сбалансированное дерево
        for (i in 1..10) {
            tree.insert(i, "Value$i")
        }
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())
        assertTrue(tree.isValidBST())

        // Удаляем элементы и проверяем балансировку
        tree.delete(5)
        assertTrue(tree.isBalanced(), "Tree should remain balanced after deleting 5")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after deleting 5")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after deleting 5")

        tree.delete(2)
        assertTrue(tree.isBalanced(), "Tree should remain balanced after deleting 2")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after deleting 2")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after deleting 2")

        tree.delete(8)
        assertTrue(tree.isBalanced(), "Tree should remain balanced after deleting 8")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after deleting 8")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after deleting 8")

        tree.delete(1)
        assertTrue(tree.isBalanced(), "Tree should remain balanced after deleting 1")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after deleting 1")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after deleting 1")

        // Проверяем оставшиеся элементы
        val remaining = setOf(3, 4, 6, 7, 9, 10)
        for (i in 1..10) {
            if (i in remaining) {
                assertNotNull(tree.search(i), "Element $i should exist")
            } else {
                assertNull(tree.search(i), "Element $i should be deleted")
            }
        }

        // Проверяем in-order обход
        assertTrue(tree.isInOrderSorted())
    }

    @Test
    fun `delete root maintains balance`() {
        tree.insert(10, "Ten")
        tree.insert(5, "Five")
        tree.insert(15, "Fifteen")
        tree.insert(3, "Three")
        tree.insert(7, "Seven")

        assertTrue(tree.delete(10))
        assertTrue(tree.isBalanced(), "Tree should remain balanced after root deletion")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after root deletion")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after root deletion")
        assertTrue(tree.isInOrderSorted(), "In-order should remain sorted after root deletion")

        assertNull(tree.search(10))
        assertNotNull(tree.search(5))
        assertNotNull(tree.search(15))
        assertNotNull(tree.search(3))
        assertNotNull(tree.search(7))
    }

    // Комплексные тесты
    @Test
    fun `complex AVL operations maintain all properties`() {
        // Вставляем в "плохом" порядке для проверки балансировки
        tree.insert(50, "A")
        tree.insert(25, "B")
        tree.insert(75, "C")
        tree.insert(10, "D")
        tree.insert(30, "E")
        tree.insert(60, "F")
        tree.insert(80, "G")
        tree.insert(5, "H")
        tree.insert(15, "I")

        // Проверяем все свойства
        assertTrue(tree.isBalanced(), "Tree should be balanced")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct")
        assertTrue(tree.isValidBST(), "Tree should be valid BST")
        assertTrue(tree.isInOrderSorted(), "In-order traversal should be sorted")

        // Проверяем конкретную последовательность
        val expectedKeys = listOf(5, 10, 15, 25, 30, 50, 60, 75, 80)
        val actualKeys = tree.inOrderList().map { it.first }
        assertEquals(expectedKeys, actualKeys)

        // Удаляем корень и проверяем свойства
        tree.delete(50)
        assertTrue(tree.isBalanced(), "Tree should remain balanced after root deletion")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after root deletion")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after root deletion")
        assertTrue(tree.isInOrderSorted(), "In-order should remain sorted after root deletion")

        // Добавляем новые элементы и проверяем балансировку
        tree.insert(35, "J")
        tree.insert(65, "K")
        assertTrue(tree.isBalanced(), "Tree should remain balanced after new insertions")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after new insertions")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after new insertions")
        assertTrue(tree.isInOrderSorted(), "In-order should remain sorted after new insertions")

        // Проверяем конечное состояние
        val finalKeys = tree.inOrderList().map { it.first }
        assertEquals(finalKeys.sorted(), finalKeys)
    }

    @Test
    fun `handles duplicate keys correctly while maintaining balance`() {
        tree.insert(10, "First")
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())
        assertTrue(tree.isValidBST())

        tree.insert(10, "Second") // Дубликат
        assertTrue(tree.isBalanced())
        assertTrue(tree.areHeightsCorrect())
        assertTrue(tree.isValidBST())

        assertEquals(Pair(10, "Second"), tree.search(10))
    }

    @Test
    fun `mixed operations maintain AVL properties`() {
        // Вставляем элементы
        for (i in 1..20) {
            tree.insert(i, "Value$i")
            // Периодически проверяем свойства
            if (i % 5 == 0) {
                assertTrue(tree.isBalanced(), "Tree should be balanced after inserting $i")
                assertTrue(tree.areHeightsCorrect(), "Heights should be correct after inserting $i")
                assertTrue(tree.isValidBST(), "Tree should be valid BST after inserting $i")
            }
        }

        // Удаляем каждый второй элемент
        for (i in 1..20 step 2) {
            assertTrue(tree.delete(i), "Should successfully delete $i")
            // Периодически проверяем свойства
            if (i % 5 == 1) {
                assertTrue(tree.isBalanced(), "Tree should be balanced after deleting $i")
                assertTrue(tree.areHeightsCorrect(), "Heights should be correct after deleting $i")
                assertTrue(tree.isValidBST(), "Tree should be valid BST after deleting $i")
            }
        }

        // Проверяем конечное состояние
        for (i in 1..20) {
            if (i % 2 == 0) {
                assertEquals(Pair(i, "Value$i"), tree.search(i))
            } else {
                assertNull(tree.search(i))
            }
        }

        // Проверяем in-order обход
        assertTrue(tree.isInOrderSorted())
        val remainingKeys = (2..20 step 2).toList()
        val actualKeys = tree.inOrderList().map { it.first }
        assertEquals(remainingKeys, actualKeys)
    }

    // Тесты на крайние случаи
    @Test
    fun `large tree remains balanced`() {
        // Вставляем 100 элементов в случайном порядке
        val values = (1..100).shuffled()

        for (value in values) {
            tree.insert(value, "Value$value")
        }

        assertTrue(tree.isBalanced(), "Large tree should remain balanced")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct in large tree")
        assertTrue(tree.isValidBST(), "Large tree should be valid BST")
        assertTrue(tree.isInOrderSorted(), "In-order should be sorted in large tree")

        // Проверяем что все элементы доступны
        for (value in 1..100) {
            assertEquals(Pair(value, "Value$value"), tree.search(value))
        }

        // Проверяем in-order обход
        val inOrderKeys = tree.inOrderList().map { it.first }
        assertEquals((1..100).toList(), inOrderKeys)
    }

    @Test
    fun `tree properties after massive deletions`() {
        // Создаем большое дерево
        for (i in 1..50) {
            tree.insert(i, "Value$i")
        }

        // Удаляем большинство элементов
        for (i in 1..45) {
            assertTrue(tree.delete(i))
        }

        // Проверяем что дерево все еще сбалансировано и валидно
        assertTrue(tree.isBalanced(), "Tree should remain balanced after massive deletions")
        assertTrue(tree.areHeightsCorrect(), "Heights should be correct after massive deletions")
        assertTrue(tree.isValidBST(), "Tree should remain valid BST after massive deletions")
        assertTrue(tree.isInOrderSorted(), "In-order should remain sorted after massive deletions")

        // Проверяем оставшиеся элементы
        for (i in 1..50) {
            if (i > 45) {
                assertEquals(Pair(i, "Value$i"), tree.search(i))
            } else {
                assertNull(tree.search(i))
            }
        }
    }
}