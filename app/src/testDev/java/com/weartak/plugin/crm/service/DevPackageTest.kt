package com.weartak.plugin.crm.service

import android.content.ComponentName
import android.content.pm.PackageManager
import com.weartak.plugin.crm.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class DevPackageTest {
    @Test
    fun devPackageUsesHostPermissionWithoutClaimingReleasePermission() {
        val context = RuntimeEnvironment.getApplication()
        val manager = context.packageManager
        assertEquals("com.weartak.plugin.crm.dev", context.packageName)
        val service = manager.getServiceInfo(
            ComponentName(context, WearTakPluginCrmService::class.java),
            0,
        )
        assertEquals("com.weartak.wearos.dev.permission.BIND_PLUGIN", service.permission)
        val declared = manager.getPackageInfo(context.packageName, PackageManager.GET_PERMISSIONS)
            .permissions.orEmpty()
        assertFalse(declared.any { it.name == "com.weartak.plugin.permission.BIND_PLUGIN" })
        assertEquals("CRM Dev", context.getString(R.string.app_name))
        assertEquals("WearTAK Plugin CRM Dev", context.getString(R.string.launcher_name))
    }
}
