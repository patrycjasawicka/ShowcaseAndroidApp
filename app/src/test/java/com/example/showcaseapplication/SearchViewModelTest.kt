package com.example.showcaseapplication

import app.cash.turbine.test
import com.example.showcaseapplication.datastore.DeviceModelDataStore
import com.example.showcaseapplication.datastore.TimestampDataStore
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class SearchViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var timestampDataStore: TimestampDataStore
    private lateinit var deviceModelDataStore: DeviceModelDataStore

    private lateinit var viewModel: SearchViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)

        timestampDataStore = mockk(relaxed = true)
        deviceModelDataStore = mockk(relaxed = true)

        viewModel = SearchViewModel(timestampDataStore, deviceModelDataStore)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }


   @Test
   fun `saveData should call saveTimeStamp and saveDeviceModel`() {
       // TODO uzupełnij test
   }

    @Test
    fun `currentTimestampFlow should emit expected value`() = runTest {
        val expectedTimestamp = "1234567890"
        coEvery { timestampDataStore.getTimestamp() } returns flowOf(expectedTimestamp)

        viewModel.getCurrentTimestampFlow().test {
            assert(awaitItem() == expectedTimestamp)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `currentDeviceModelFlow should emit expected value`() = runTest {
        val expectedDeviceModel = "Pixel 8 Pro"
        coEvery { deviceModelDataStore.getDeviceModel() } returns flowOf(expectedDeviceModel)

        viewModel.getCurrentDeviceModelFlow().test {
            assert(awaitItem() == expectedDeviceModel)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
