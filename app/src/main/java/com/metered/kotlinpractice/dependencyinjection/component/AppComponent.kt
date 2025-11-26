package com.metered.kotlinpractice.dependencyinjection.component

import android.app.Application
import com.metered.kotlinpractice.app.BaseApp
import com.metered.kotlinpractice.dependencyinjection.module.ApplicationModule
import dagger.BindsInstance
import dagger.Component
import dagger.android.AndroidInjectionModule
import dagger.android.AndroidInjector
import dagger.android.support.AndroidSupportInjectionModule

// Bridge between @Inject and @Module — connects all dependency providers (@Module) with the classes that request dependencies (@Inject)
@Component(
    modules = [AndroidSupportInjectionModule::class, AndroidInjectionModule::class, ApplicationModule::class]
)
interface AppComponent : AndroidInjector<BaseApp> {

    // Builder interface — used to construct the Dagger component manually and bind runtime instances (like Application)
    @Component.Builder
    interface Builder {

        // @BindsInstance — tells Dagger to use the given instance (Application) for any dependency that requires it
        @BindsInstance
        fun application(application: Application): Builder

        // Used to add ApplicationModule manually to the component during construction
        fun appModule(appModule: ApplicationModule): Builder

        // Builds and returns the final AppComponent instance
        fun build(): AppComponent
    }

    // Defines where the injection should start (the root of dependency graph)
    // Here it tells Dagger to inject dependencies into BaseApp when the application starts
    override fun inject(baseApp: BaseApp?)
}
