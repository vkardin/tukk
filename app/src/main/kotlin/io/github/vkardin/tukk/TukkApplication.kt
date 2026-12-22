package io.github.vkardin.tukk

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import io.github.vkardin.tukk.update.ReleaseUpdater
import io.github.vkardin.tukk.update.UpdateJob
import javax.inject.Inject

@HiltAndroidApp
class TukkApplication : Application() {
    @Inject lateinit var updater: ReleaseUpdater

    override fun onCreate() {
        super.onCreate()
        if (updater.supported) UpdateJob.schedule(this)
    }
}
