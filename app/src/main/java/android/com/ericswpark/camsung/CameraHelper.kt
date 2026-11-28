package android.com.ericswpark.camsung

import android.content.ContentResolver
import android.content.Context
import android.os.Build
import android.provider.Settings
import android.widget.Toast

class CameraHelper {
    companion object {
        @Suppress("SpellCheckingInspection")
        private const val PROP_STRING = "csc_pref_camera_forced_shuttersound_key"

        fun isCameraMuted(contentResolver: ContentResolver): Boolean {
            return try {
                val propValue = Settings.System.getInt(contentResolver, PROP_STRING)
                propValue == 0
            } catch (_: Settings.SettingNotFoundException) {
                false
            }
        }

        fun setCameraMute(contentResolver: ContentResolver): Boolean {
            return cameraSetting(contentResolver, 0)
        }

        fun enableCameraMuteFromAction(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
                !Settings.System.canWrite(context)
            ) {
                Toast.makeText(context, R.string.camera_mute_permission_required, Toast.LENGTH_SHORT).show()
                return
            }

            try {
                val resolver = context.contentResolver
                if (setCameraMute(resolver) && isCameraMuted(resolver)) return
            } catch (_: SecurityException) {
                // SettingsProvider can reject this write on some firmware versions.
            }

            Toast.makeText(context, R.string.camera_mute_apply_failed, Toast.LENGTH_SHORT).show()
        }

        fun setCameraUnmute(contentResolver: ContentResolver) {
            cameraSetting(contentResolver, 1)
        }

        private fun cameraSetting(contentResolver: ContentResolver, value: Int): Boolean {
            return Settings.System.putInt(contentResolver, PROP_STRING, value)
        }
    }
}