package com.metered.kotlinpractice.app

import com.metered.kotlinpractice.dependencyinjection.module.ApplicationModule
import dagger.android.AndroidInjector
import dagger.android.DaggerApplication

class BaseApp : DaggerApplication() {
    override fun applicationInjector(): AndroidInjector<out DaggerApplication?>? {
        // Creates the component manually using the Builder
      /*  val appComponent = DaggerAppComponent.builder()
            .application(this)                     // Binds Application instance
            .appModule(ApplicationModule(this))    // Adds ApplicationModule
            .build()
        appComponent.inject(this)
        return appComponent*/
        TODO("Not yet implemented")
    }



}