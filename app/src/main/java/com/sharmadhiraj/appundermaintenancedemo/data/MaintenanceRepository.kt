package com.sharmadhiraj.appundermaintenancedemo.data

import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

interface MaintenanceRepository {
    fun observe(): Flow<Maintenance>
}

class FirebaseMaintenanceRepository : MaintenanceRepository {

    override fun observe(): Flow<Maintenance> = callbackFlow {
        val reference = Firebase.database.reference
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                trySend(snapshot.toMaintenance())
            }

            override fun onCancelled(error: DatabaseError) = Unit
        }
        reference.addValueEventListener(listener)
        awaitClose { reference.removeEventListener(listener) }
    }

    private fun DataSnapshot.toMaintenance() = Maintenance.from(
        isUnderMaintenance = child(KEY_STATUS).getValue(Boolean::class.java),
        message = child(KEY_MESSAGE).getValue(String::class.java),
    )

    private companion object {
        const val KEY_STATUS = "is_under_maintenance"
        const val KEY_MESSAGE = "under_maintenance_message"
    }
}
