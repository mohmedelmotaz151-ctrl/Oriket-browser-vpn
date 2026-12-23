package com.orkeit.browservpn

import android.app.Activity
import android.content.Intent
import android.net.Uri

/**
 * Google Play builds must update through Google Play only. This opens the
 * app's Play Store page instead of downloading or installing any package.
 */
internal fun checkForOriketUpdate(activity: Activity, report: (String) -> Unit) {
    report("جارٍ فتح صفحة التطبيق في Google Play للتحقق من التحديثات…")
    val marketIntent = Intent(
        Intent.ACTION_VIEW,
        Uri.parse("market://details?id=${activity.packageName}")
    ).apply { setPackage("com.android.vending") }
    try {
        activity.startActivity(marketIntent)
    } catch (_: Exception) {
        try {
            activity.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=${activity.packageName}")
                )
            )
        } catch (_: Exception) {
            report("تعذر فتح Google Play. تحقق من اتصال الإنترنت وحاول مجددًا.")
        }
    }
}
