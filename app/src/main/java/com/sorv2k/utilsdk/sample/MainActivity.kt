package com.sorv2k.utilsdk.sample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sorv2k.utilsdk.datetime.DateTimeUtils
import com.sorv2k.utilsdk.device.DeviceUtils
import com.sorv2k.utilsdk.network.NetworkUtils
import com.sorv2k.utilsdk.permission.PermissionUtils
import com.sorv2k.utilsdk.storage.StorageUtils
import com.sorv2k.utilsdk.string.StringUtils
import com.sorv2k.utilsdk.ui.ToastUtils
import com.sorv2k.utilsdk.sample.databinding.ActivityMainBinding

/**
 * Sample app entry point that demonstrates every UtilSDK utility.
 *
 * All results are displayed in a scrollable [androidx.recyclerview.widget.RecyclerView] using
 * [DemoAdapter]. A Floating Action Button triggers a data refresh. Runtime permissions are
 * requested on launch via [PermissionHandler] and the permission section updates automatically
 * after the user grants or denies them.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val demoItems = mutableListOf<DemoItem>()

    // PermissionHandler MUST be a property (not created inside onCreate) so the
    // ActivityResultLauncher is registered before onStart.
    private val permissionHandler = PermissionHandler(this) { _ ->
        // Rebuild the full list so the permission section reflects the updated grants
        rebuildAndRefresh()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        buildDemoItems()
        binding.recyclerView.adapter = DemoAdapter(demoItems)

        // Request all dangerous permissions on first launch
        permissionHandler.requestAll()

        binding.fabRefresh.setOnClickListener {
            ToastUtils.showShort(this, "Refreshing…")
            rebuildAndRefresh()
        }
    }

    // ── Data builders ─────────────────────────────────────────────────────────

    private fun buildDemoItems() {
        demoItems.clear()
        addNetworkSection()
        addPermissionSection()
        addDateTimeSection()
        addStringSection()
        addDeviceSection()
        addStorageSection()
    }

    private fun rebuildAndRefresh() {
        buildDemoItems()
        binding.recyclerView.adapter = DemoAdapter(demoItems)
    }

    // ── Section builders ──────────────────────────────────────────────────────

    private fun addNetworkSection() {
        demoItems += DemoItem.Header("Network Utils")
        demoItems += DemoItem.Result(
            "isNetworkAvailable()",
            NetworkUtils.isNetworkAvailable(this).toString()
        )
        demoItems += DemoItem.Result(
            "isWifiConnected()",
            NetworkUtils.isWifiConnected(this).toString()
        )
        demoItems += DemoItem.Result(
            "isMeteredConnection()",
            NetworkUtils.isMeteredConnection(this).toString()
        )
    }

    private fun addPermissionSection() {
        demoItems += DemoItem.Header("Permission Utils")
        demoItems += DemoItem.Result(
            "hasCameraPermission()",
            PermissionUtils.hasCameraPermission(this).toString()
        )
        demoItems += DemoItem.Result(
            "hasLocationPermission()",
            PermissionUtils.hasLocationPermission(this).toString()
        )
        demoItems += DemoItem.Result(
            "hasStoragePermission()",
            PermissionUtils.hasStoragePermission(this).toString()
        )
    }

    private fun addDateTimeSection() {
        val now = System.currentTimeMillis()
        val fiveMinAgo = now - 5 * 60 * 1000L
        val twoDaysAgo = now - 2 * 24 * 60 * 60 * 1000L
        val yesterday = now - 24 * 60 * 60 * 1000L

        demoItems += DemoItem.Header("DateTime Utils")
        demoItems += DemoItem.Result(
            "formatDate(now, \"dd MMM yyyy\")",
            DateTimeUtils.formatDate(now, "dd MMM yyyy")
        )
        demoItems += DemoItem.Result(
            "formatDate(now, \"hh:mm a\")",
            DateTimeUtils.formatDate(now, "hh:mm a")
        )
        demoItems += DemoItem.Result(
            "getRelativeTime(5 min ago)",
            DateTimeUtils.getRelativeTime(fiveMinAgo)
        )
        demoItems += DemoItem.Result(
            "getRelativeTime(2 days ago)",
            DateTimeUtils.getRelativeTime(twoDaysAgo)
        )
        demoItems += DemoItem.Result(
            "isToday(now)",
            DateTimeUtils.isToday(now).toString()
        )
        demoItems += DemoItem.Result(
            "isToday(yesterday)",
            DateTimeUtils.isToday(yesterday).toString()
        )
        demoItems += DemoItem.Result(
            "isSameDay(now, now)",
            DateTimeUtils.isSameDay(now, now).toString()
        )
        demoItems += DemoItem.Result(
            "isSameDay(now, yesterday)",
            DateTimeUtils.isSameDay(now, yesterday).toString()
        )
    }

    private fun addStringSection() {
        demoItems += DemoItem.Header("String Utils")
        demoItems += DemoItem.Result(
            "isValidEmail(\"test@example.com\")",
            StringUtils.isValidEmail("test@example.com").toString()
        )
        demoItems += DemoItem.Result(
            "isValidEmail(\"not-an-email\")",
            StringUtils.isValidEmail("not-an-email").toString()
        )
        demoItems += DemoItem.Result(
            "isValidPhone(\"+1 555 123 4567\")",
            StringUtils.isValidPhone("+1 555 123 4567").toString()
        )
        demoItems += DemoItem.Result(
            "truncate(\"Hello World Long String\", 10)",
            StringUtils.truncate("Hello World Long String", 10)
        )
        demoItems += DemoItem.Result(
            "toTitleCase(\"hello world sdk\")",
            StringUtils.toTitleCase("hello world sdk")
        )
        demoItems += DemoItem.Result(
            "maskEmail(\"hello@example.com\")",
            StringUtils.maskEmail("hello@example.com")
        )
    }

    private fun addDeviceSection() {
        demoItems += DemoItem.Header("Device Utils")
        demoItems += DemoItem.Result(
            "getDeviceModel()",
            DeviceUtils.getDeviceModel()
        )
        demoItems += DemoItem.Result(
            "getAndroidVersion()",
            DeviceUtils.getAndroidVersion()
        )
        demoItems += DemoItem.Result(
            "getAppVersionName()",
            DeviceUtils.getAppVersionName(this)
        )
        demoItems += DemoItem.Result(
            "isTablet()",
            DeviceUtils.isTablet(this).toString()
        )
        demoItems += DemoItem.Result(
            "getScreenDensity()",
            DeviceUtils.getScreenDensity(this)
        )
    }

    private fun addStorageSection() {
        val available = StorageUtils.getAvailableInternalStorage()
        val total = StorageUtils.getTotalInternalStorage()

        demoItems += DemoItem.Header("Storage Utils")
        demoItems += DemoItem.Result(
            "getAvailableInternalStorage()",
            StorageUtils.formatBytes(available)
        )
        demoItems += DemoItem.Result(
            "getTotalInternalStorage()",
            StorageUtils.formatBytes(total)
        )
        demoItems += DemoItem.Result(
            "formatBytes(1_073_741_824L)",
            StorageUtils.formatBytes(1_073_741_824L)
        )
    }
}
