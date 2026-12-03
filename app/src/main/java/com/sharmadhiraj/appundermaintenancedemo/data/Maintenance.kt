package com.sharmadhiraj.appundermaintenancedemo.data

data class Maintenance(
    val isUnderMaintenance: Boolean = false,
    val message: String = "",
) {
    companion object {
        fun from(isUnderMaintenance: Boolean?, message: String?) =
            Maintenance(isUnderMaintenance ?: false, message.orEmpty())
    }
}
