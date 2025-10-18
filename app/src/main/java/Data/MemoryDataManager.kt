package Data

import Entity.Person

object MemoryDataManager: IDataManager {
    private var personList = mutableListOf<Person>()

    /// Fist method
    override fun add(person: Person){
        personList.add(person)
    }

    /// Second method remove
    override fun remove(id: String){
        personList.removeIf { it.ID.trim() == id.trim()}
    }

    /// Third method update
    override fun update(person: Person) {
        remove(person.ID)
        add(person)
    }

    /// Fourth method getAll
    override fun getAll() = personList

    /// fifth method getById
    override  fun getById(id: String): Person?{
        val result = personList.filter { it.ID.trim() == id.trim()}
        return if(result.any()) result[0] else null
    }

    /// sixth method getByFullName
    override fun getByFullName(fullName: String): Person?{
        val result = personList.filter{it.FullName().trim() == fullName.trim()}
        return if(result.any()) result[0] else null
    }
}