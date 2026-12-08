// COMP2850 Portfolio: Week 4
// ToDoList class

import kotlinx.datetime.LocalDate
import kotlin.io.path.Path
import kotlin.io.path.forEachLine
import kotlin.io.path.writer

class ToDoList() {
    private val items = mutableListOf<ToDoItem>()

    val size get() = items.size
    val notStarted get() = items.count { it.status == ItemStatus.NotStarted }  // compute no. of items with NotStarted status
    val inProgress get() = items.count { it.status == ItemStatus.InProgress }  // compute no. of items with InProgress status
    val done get() = items.count { it.status == ItemStatus.Done }         // compute no. of items with Done status
    val overdue get() = items.count {it.isOverdue()}      // compute no. of overdue items

    constructor(filename: String): this() {
        load(filename)
    }

    // reverse of save(): line by line split into 3 parts and convert to ToDoItem and then add to ToDoList
    fun load(filename: String) {
        Path(filename).forEachLine { line -> // names current line "line"
            val (date, status, description) = line.split(":", limit = 3)
            add(ToDoItem(LocalDate.parse(date), ItemStatus.valueOf(status), description)) // 
        }
    }

    fun save(filename: String) {
        Path(filename).writer().use {
            for (item in items) {
                it.write("$item\n")
            }
        }
    }

    fun add(vararg item: ToDoItem) = item.forEach { items.add(it) }

    // clears list then adds back remaining and returns true if any were removed
    fun deleteDone(): Boolean {
        val remaining = items.filter { it.status != ItemStatus.Done }
        val removed = remaining.size < items.size 
        items.clear()
        items.addAll(remaining)
        return removed
    }

    fun getItems(status: ItemStatus? = null): List<ToDoItem> {
        // null means no filter so return all items
        return items.filter { status == null || it.status == status }
    }

    fun getItemsDueOn(date: LocalDate): List<ToDoItem> {
        // true for items where due date = given date
        return items.filter { it.dueDate == date }
    }
}
