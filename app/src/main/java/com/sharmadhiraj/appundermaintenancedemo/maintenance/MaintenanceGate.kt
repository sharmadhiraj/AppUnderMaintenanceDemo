package com.sharmadhiraj.appundermaintenancedemo.maintenance

import android.app.Activity
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sharmadhiraj.appundermaintenancedemo.R
import com.sharmadhiraj.appundermaintenancedemo.data.Maintenance

@Composable
fun MaintenanceGate(
    viewModel: MaintenanceViewModel = viewModel(),
    content: @Composable () -> Unit,
) {
    val maintenance by viewModel.maintenance.collectAsStateWithLifecycle()
    content()
    if (maintenance.isUnderMaintenance) {
        MaintenanceDialog(maintenance)
    }
}

@Composable
private fun MaintenanceDialog(maintenance: Maintenance) {
    val activity = LocalContext.current as? Activity
    AlertDialog(
        onDismissRequest = {},
        title = { Text(stringResource(R.string.maintenance_title)) },
        text = { Text(maintenance.message.ifBlank { stringResource(R.string.maintenance_default_message) }) },
        confirmButton = {
            TextButton(onClick = { activity?.finishAffinity() }) {
                Text(stringResource(R.string.close_app))
            }
        },
    )
}
