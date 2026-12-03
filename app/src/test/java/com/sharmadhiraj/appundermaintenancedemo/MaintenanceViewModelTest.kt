package com.sharmadhiraj.appundermaintenancedemo

import com.sharmadhiraj.appundermaintenancedemo.data.Maintenance
import com.sharmadhiraj.appundermaintenancedemo.data.MaintenanceRepository
import com.sharmadhiraj.appundermaintenancedemo.maintenance.MaintenanceViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MaintenanceViewModelTest {

    private val source = MutableSharedFlow<Maintenance>()
    private val repository = object : MaintenanceRepository {
        override fun observe(): Flow<Maintenance> = source
    }

    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun missingValuesMeanNotUnderMaintenance() {
        assertEquals(Maintenance(false, ""), Maintenance.from(null, null))
    }

    @Test
    fun startsNotUnderMaintenance() {
        assertFalse(MaintenanceViewModel(repository).maintenance.value.isUnderMaintenance)
    }

    @Test
    fun followsRepositoryUpdates() = runTest {
        val viewModel = MaintenanceViewModel(repository)
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.maintenance.collect {} }

        source.emit(Maintenance(true, "Back at 5pm"))
        assertEquals(Maintenance(true, "Back at 5pm"), viewModel.maintenance.value)

        source.emit(Maintenance(false, "Back at 5pm"))
        assertFalse(viewModel.maintenance.value.isUnderMaintenance)
    }
}
