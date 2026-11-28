package android.com.ericswpark.camsung

import android.app.Activity
import android.content.Intent
import android.os.Bundle

class EnableCameraMuteActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent.action == Intent.ACTION_VIEW) {
            CameraHelper.enableCameraMuteFromAction(this)
        }
        finish()
    }
}
