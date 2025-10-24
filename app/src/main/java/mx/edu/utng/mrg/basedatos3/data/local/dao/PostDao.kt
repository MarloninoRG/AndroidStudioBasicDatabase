package mx.edu.utng.mrg.basedatos3.data.local.dao

import androidx.room.*
import mx.edu.utng.mrg.basedatos3.data.local.entity.Post

@Dao
interface PostDao {
    //Consultar todo
    @Query ("SELECT * FROM posts ORDER BY id DESC")
    suspend fun getAll(): List<Post>

    //Insertar un elemento
    @Insert
    suspend fun insert (post:Post)

    //Eliminar un elemento
    @Delete
    suspend fun delete (post:Post)
}