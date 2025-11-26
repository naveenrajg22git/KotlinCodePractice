package com.metered.kotlinpractice.dependencyinjection.scope

import javax.inject.Qualifier

@Qualifier
// Marks this annotation as a Qualifier — used to distinguish between different objects of the same type
// Example: You might have two different Context objects (ApplicationContext vs ActivityContext),
// and @Qualifier helps Dagger know which one to inject.

@Retention(AnnotationRetention.RUNTIME)
// Defines how long this annotation is retained.
// RUNTIME means it will be available to Dagger at runtime via reflection — required for dependency injection to work.

annotation class PerApplication
// Custom annotation name that represents an Application-level qualifier.
// You can use @PerApplication to tag dependencies that live as long as the Application itself
// (for example, singletons or app-wide dependencies like Retrofit, SharedPreferences, etc.)
