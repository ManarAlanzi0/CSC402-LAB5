package sa.edu.iau.cshj.manarstudyplanner

import kotlinx.serialization.Serializable

@Serializable
object PlannerHome

@Serializable
data class TaskDetail(val title: String)