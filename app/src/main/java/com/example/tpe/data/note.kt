package  com.example.tpe.data
data class Note(
             val id:Int,
             val title:String,
             val description:String,
             val category:String,
             val date:String,
             val pinned:Boolean=false
)