plugins {
	id("com.android.application") version "9.5.3" apply false
	id("com.google.protobuf") version "0.10.1" apply false
}

// The manual APK workflow still calls `gradle androidGitVersion`, but that
// task was removed upstream when the gladed plugin was replaced by inline
// version code in android/build.gradle.kts. Keep a no-op task so the
// workflow step passes; the real version is computed in android/build.gradle.kts.
tasks.register("androidGitVersion") {
	doLast {
		println("androidGitVersion: version is computed inline in android/build.gradle.kts")
	}
}
