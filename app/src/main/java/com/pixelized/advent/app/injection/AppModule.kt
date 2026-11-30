package com.pixelized.advent.app.injection


import com.pixelized.advent.app.ui.navigation.destination.MainScreenDestination
import com.pixelized.advent.app.ui.navigation.main.MainNavigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.hilt.android.scopes.ActivityRetainedScoped

@Module
@InstallIn(ActivityRetainedComponent::class)
object AppModule {

    @Provides
    @ActivityRetainedScoped
    fun provideMainNavigator(): MainNavigator {
        return MainNavigator(startDestination = MainScreenDestination)
    }
}
