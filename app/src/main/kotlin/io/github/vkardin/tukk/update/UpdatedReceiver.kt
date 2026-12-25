package io.github.vkardin.tukk.update

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/** Android closes an app to update it and does not let it open itself again: a notification is the way back. */
@AndroidEntryPoint
class UpdatedReceiver : BroadcastReceiver() {
    @Inject lateinit var updater: ReleaseUpdater

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        UpdateNotice.clear(context)
        if (updater.takeReopen()) UpdateNotice.done(context)
    }
}
