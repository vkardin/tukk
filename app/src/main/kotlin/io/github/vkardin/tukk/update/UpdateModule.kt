package io.github.vkardin.tukk.update

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.vkardin.tukk.core.data.AppUpdater

@Module
@InstallIn(SingletonComponent::class)
abstract class UpdateModule {
    @Binds
    abstract fun appUpdater(impl: ReleaseUpdater): AppUpdater
}
